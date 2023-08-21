package com.selab.iptv.controller;

import org.json.JSONObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@CrossOrigin
@RestController
public class HttpController {

    private static final java.lang.String API_BASE_URL = "http://localhost:4863/system/";

    @GetMapping("/reboot")
    public ResponseEntity<String> reboot(@RequestParam String id) {
        String apiUrl = API_BASE_URL + "reboot?id=" + id;
        String result = executeApiCall(apiUrl);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/tvon")
    public ResponseEntity<String> tvOn(@RequestParam String id) {
        String apiUrl = API_BASE_URL + "tvon?id=" + id;
        String result = executeApiCall(apiUrl);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/tvoff")
    public ResponseEntity<String> tvOff(@RequestParam String id) {
        String apiUrl = API_BASE_URL + "tvoff?id=" + id;
        String result = executeApiCall(apiUrl);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/mute")
    public ResponseEntity<String> mute(@RequestParam String id) {
        String apiUrl = API_BASE_URL + "mute?id=" + id;
        String result = executeApiCall(apiUrl);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/volume")
    public ResponseEntity<String> volume(@RequestParam String id, @RequestParam String volume) {
        String apiUrl = API_BASE_URL + "volume?id=" + id + "&volume=" + volume;
        String result = executeApiCall(apiUrl);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/h1")
    public ResponseEntity<String> hdmi1(@RequestParam String id) {
        String apiUrl = API_BASE_URL + "h1?id=" + id;
        String result = executeApiCall(apiUrl);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/h2")
    public ResponseEntity<String> hdmi2(@RequestParam String id) {
        String apiUrl = API_BASE_URL + "h2?id=" + id;
        String result = executeApiCall(apiUrl);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @GetMapping("/h3")
    public ResponseEntity<String> hdmi3(@RequestParam String id) {
        String apiUrl = API_BASE_URL + "h3?id=" + id;
        String result = executeApiCall(apiUrl);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    private String executeApiCall(String apiUrl) {
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "application/json");

            int responseCode = connection.getResponseCode();
            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            if (responseCode == HttpURLConnection.HTTP_OK) {
                JSONObject jsonResponse = new JSONObject(response.toString());
                String result = jsonResponse.getString("result");
                return result;
            } else {
                System.out.println("오류 코드 : " + responseCode);
                return "오류 발생";
            }
        } catch (Exception e) {
            return "에러 발생";
        }
    }
}
