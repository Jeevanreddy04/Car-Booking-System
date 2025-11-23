<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.project.Car" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Available Cars</title>

<style>
    body {
        background-color: #1a1a1a;
        margin: 0;
        padding: 30px;
        font-family: Arial, sans-serif;
        display: flex;
        flex-direction: column;
        align-items: center;
        color: white;
    }

    h1 {
        font-size: 48px;
        font-weight: 800;
        margin-bottom: 30px;
        text-shadow: 2px 2px 4px rgba(255,255,255,0.2);
    }

    .car-card {
        width: 400px;
        background: #ffffff;
        border-radius: 15px;
        padding: 20px;
        margin: 15px 0;
        box-shadow: 0px 4px 15px rgba(255, 0, 0, 0.5);
        color: black;
        border-left: 8px solid red;
        transition: 0.3s ease;
    }

    .car-card:hover {
        transform: scale(1.05);
        box-shadow: 0px 6px 25px rgba(255, 0, 0, 0.8);
    }

    .car-title {
        font-size: 26px;
        font-weight: 900;
        color: #d10000;
        margin-bottom: 10px;
    }

    .car-details p {
        margin: 6px 0;
        font-size: 18px;
        font-weight: 500;
    }
</style>

</head>
<body>

<h1>Available Cars</h1>

<%
    List<Car> cars = (List<Car>) request.getAttribute("carlist");
    for (Car c : cars) {
%>

<div class="car-card">
    
    <div class="car-title"><%= c.getCarname() %></div>

    <div class="car-details">
        <p><b>Model:</b> <%= c.getModel() %></p>
        <p><b>Car Number:</b> <%= c.getCarno() %></p>
        <p><b>ID:</b> <%= c.getId() %></p>
        
    </div>

</div>

<% } %>

</body>
</html>
