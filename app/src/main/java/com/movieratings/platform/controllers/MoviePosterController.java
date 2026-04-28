package com.movieratings.platform.controllers;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;

import java.util.HashMap;
import java.util.Map;
import org.json.simple.JSONObject;

public class MoviePosterController implements RequestHandler<APIGatewayProxyRequestEvent, APIGatewayProxyResponseEvent> {

    @Override
    public APIGatewayProxyResponseEvent handleRequest(APIGatewayProxyRequestEvent request, Context context) {
        APIGatewayProxyResponseEvent response = new APIGatewayProxyResponseEvent();
        Map<String, String> headers = new HashMap<>();

        // Get Content-Type
        String contentType = "application/json";
        if (request.getHeaders() != null && request.getHeaders().containsKey("Content-Type")) {
            contentType = request.getHeaders().get("Content-Type");
        }

        headers.put("Content-Type", contentType);
        response.setHeaders(headers);

        // Get movie_id
        Map<String, String> pathParameters = request.getPathParameters();
        if (pathParameters == null || !pathParameters.containsKey("movie_id") || pathParameters.get("movie_id").isEmpty()) {
            return buildErrorResponse(response, contentType, "movie id is required", 400);
        }

        String movieIdStr = pathParameters.get("movie_id");

        int movieId;
        try {
            movieId = Integer.parseInt(movieIdStr);
        } catch (NumberFormatException e) {
            return buildErrorResponse(response, contentType, "invalid movie id", 400);
        }

        if (movieId < 1 || movieId > 999999) {
            return buildErrorResponse(response, contentType, "movie id is out of range", 400);
        }

        // Response Successfully
        if (contentType.equals("text/plain")) {
            String plainText = "movie_id: " + movieId + "\n" +
                    "poster_url: https://example.com/posters/" + movieId + ".jpg\n" +
                    "poster_size: 1024000\n" +
                    "message: post details fetched successfully";

            response.setStatusCode(200);
            response.setBody(plainText);
        } else {
            Map<String, Object> jsonMap = new HashMap<>();
            jsonMap.put("movie_id", movieId);
            jsonMap.put("poster_url", "https://example.com/posters/" + movieId + ".jpg");
            jsonMap.put("poster_size", 1024000);
            jsonMap.put("message", "post details fetched successfully");

            JSONObject jsonObject = new JSONObject(jsonMap);
            response.setStatusCode(200);
            response.setBody(jsonObject.toString());
        }

        return response;
    }

    private APIGatewayProxyResponseEvent buildErrorResponse(
            APIGatewayProxyResponseEvent response,
            String contentType,
            String errorMessage,
            int statusCode) {

        if (contentType.equals("text/plain")) {
            response.setBody("error: " + errorMessage);
        } else {
            Map<String, String> errorMap = new HashMap<>();
            errorMap.put("error", errorMessage);
            JSONObject errorJson = new JSONObject(errorMap);
            response.setBody(errorJson.toString());
        }

        response.setStatusCode(statusCode);
        return response;
    }
}