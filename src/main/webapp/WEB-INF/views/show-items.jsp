<%@ page import="java.util.List" %>
<%@ page import="com.item.itemserviceservlet.model.Item" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Items List</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f4f6f9;
            margin: 0;
            padding: 20px;
            color: #333;
        }

        h1 {
            text-align: center;
            color: #333;
            margin-bottom: 25px;
        }

        .top-actions {
            display: flex;
            justify-content: center;
            gap: 15px;
            margin-bottom: 30px;
        }

        .add-btn, .logout-btn {
            display: inline-block;
            padding: 10px 18px;
            border-radius: 6px;
            text-decoration: none;
            font-size: 15px;
            font-weight: bold;
            transition: background 0.3s;
            color: white;
        }

        .add-btn {
            background: #28a745;
        }
        .add-btn:hover {
            background: #218838;
        }

        .logout-btn {
            background: #dc3545;
        }
        .logout-btn:hover {
            background: #c82333;
        }

        .items-container {
            display: flex;
            flex-wrap: wrap;
            justify-content: center;
            gap: 20px;
        }

        .item-card {
            background: #fff;
            border-radius: 10px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.15);
            padding: 20px;
            width: 220px;
            transition: transform 0.2s, box-shadow 0.2s;
            text-align: center;
        }

        .item-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 6px 18px rgba(0,0,0,0.25);
        }

        .item-card h2 {
            margin: 0 0 10px 0;
            font-size: 20px;
            color: #007bff;
        }

        .item-card p {
            margin: 5px 0;
            font-size: 15px;
            color: #555;
        }

        .price {
            font-weight: bold;
            color: #28a745;
        }

        .view-btn {
            display: inline-block;
            margin-top: 10px;
            padding: 8px 15px;
            background: #007bff;
            color: white;
            border: none;
            border-radius: 6px;
            text-decoration: none;
            font-size: 14px;
            transition: background 0.3s;
        }

        .view-btn:hover {
            background: #0056b3;
        }

    </style>
</head>
<body>
<h1>Available Items</h1>

<div class="top-actions">
    <a class="add-btn" href="ItemController?action=addItem">➕ Add New Item</a>
    <a class="logout-btn" href="UserController?action=logout">🚪 Logout</a>
</div>

<div class="items-container">
    <%
        List<Item> items = (List<Item>) request.getAttribute("items");
        if (items != null) {
            for (Item item : items) {
    %>
    <div class="item-card">
        <h2><%= item.getName() %></h2>
        <p class="price">Price: $<%= item.getPrice() %></p>
        <p>Total Number: <%= item.getTotal_number() %></p>

        <a class="view-btn" href="ItemController?action=getItem&id=<%= item.getId() %>">View</a>
        <a class="view-btn" href="ItemController?action=deleteItem&id=<%= item.getId() %>">Delete</a>
        <a class="view-btn" href="ItemController?action=updateItem&id=<%= item.getId() %>">Update</a>
    </div>
    <%
        }
    } else {
    %>
    <p style="color:white; text-align:center;">No items found.</p>
    <% } %>
</div>
</body>
</html>


