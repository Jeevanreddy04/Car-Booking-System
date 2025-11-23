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
        width: 420px;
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

    /* ---------- FORM STYLING ---------- */

    .booking-form {
        margin-top: 15px;
        padding: 18px;
        background: #f5f5f5;
        border-radius: 12px;
        box-shadow: inset 0 0 10px rgba(255,0,0,0.2);
    }

    .booking-form label {
        font-size: 16px;
        font-weight: bold;
        color: #b30000;
        display: block;
        margin: 8px 0 5px;
    }

    .booking-form input {
        width: 100%;
        padding: 10px;
        border: 2px solid #d10000;
        border-radius: 8px;
        margin-bottom: 12px;
        font-size: 15px;
        outline: none;
        transition: 0.3s;
    }

    .booking-form input:focus {
        border-color: black;
        box-shadow: 0 0 8px rgba(255,0,0,0.5);
    }

    .book-btn {
        width: 100%;
        padding: 12px;
        background: red;
        color: white;
        font-size: 18px;
        border: none;
        border-radius: 10px;
        cursor: pointer;
        font-weight: bold;
        transition: 0.3s;
    }

    .book-btn:hover {
        background: #b00000;
        transform: scale(1.03);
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

    <!-- -------- BOOKING FORM -------- -->
    <div class="booking-form">
        <form action="booking">

            <input type="hidden" name="carid" value="<%= c.getId() %>">

            <label>Name</label>
            <input type="text" name="name" required>

            <label>Phone Number</label>
            <input type="number" name="phone" required>

            <label>From Date</label>
            <input type="date" name="from" required>

            <label>To Date</label>
            <input type="date" name="to" required>

            <button type="submit" class="book-btn">Book Now</button>

        </form>
    </div>

</div>

<% } %>

</body>
</html>
