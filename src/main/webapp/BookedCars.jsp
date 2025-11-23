<%@ page import="java.util.List" %>
<%@ page import="com.project.Car" %>

<!DOCTYPE html>
<html>
<head>
<title>Booked Cars</title>
<style>
    body { font-family: Arial; background: #f4f4f4; padding: 20px; }
    table { width: 70%; margin: auto; border-collapse: collapse; }
    th, td { padding: 10px; border: 1px solid #ccc; text-align: center; }
    th { background: black; color: white; }
    button {
        padding: 6px 15px;
        background: green;
        color: white;
        border: none;
        cursor: pointer;
        border-radius: 5px;
    }
</style>
</head>
<body>

<h2 style="text-align:center;">Booked Cars List</h2>

<table>
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Model</th>
    <th>Status</th>
    <th>Action</th>
</tr>

<%
    List<Car> cars = (List<Car>) request.getAttribute("bookedCars");
    if (cars != null && !cars.isEmpty()) {
        for (Car c : cars) {
%>
<tr>
    <td><%= c.getId() %></td>
    <td><%= c.getCarname() %></td>
    <td><%= c.getModel() %></td>
    <td><%= c.getStatus() %></td>

    <!-- COMPLETE BUTTON -->
    <td>
        <form action="CompleteBooking" method="post">
            <input type="hidden" name="carid" value="<%= c.getId() %>">
            <button type="submit">Complete</button>
        </form>
    </td>
</tr>
<%
        }
    } else {
%>
<tr>
    <td colspan="5">No cars booked yet.</td>
</tr>
<%
    }
%>

</table>
</body>
</html>
