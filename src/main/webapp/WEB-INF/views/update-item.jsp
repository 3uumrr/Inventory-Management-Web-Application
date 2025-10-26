<%@ page import="com.item.itemserviceservlet.model.Item" %><%--
  Created by IntelliJ IDEA.
  User: Express
  Date: 9/8/2025
  Time: 10:32 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html lang="en">
<head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width,initial-scale=1" />
    <title>Product Form</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f6f8fb;
            margin: 0;
            padding: 0;
        }

        .container {
            max-width: 500px;
            margin: 60px auto;
            background: #fff;
            padding: 30px 25px;
            border-radius: 12px;
            box-shadow: 0 6px 18px rgba(0,0,0,0.1);
        }

        h1 {
            text-align: center;
            color: #333;
            margin-bottom: 25px;
        }

        .form-group {
            margin-bottom: 18px;
        }

        label {
            display: block;
            margin-bottom: 6px;
            font-weight: bold;
            color: #555;
        }

        input[type="text"],
        input[type="number"] {
            width: 100%;
            padding: 10px 12px;
            border: 1px solid #ccc;
            border-radius: 8px;
            font-size: 15px;
            box-sizing: border-box;
        }

        input:focus {
            outline: none;
            border-color: #4f46e5;
            box-shadow: 0 0 5px rgba(79,70,229,0.3);
        }

        .actions {
            text-align: center;
            margin-top: 20px;
        }

        button {
            padding: 10px 18px;
            font-size: 15px;
            font-weight: bold;
            border: none;
            border-radius: 8px;
            cursor: pointer;
        }

        .btn-primary {
            background: #4f46e5;
            color: white;
            transition: background 0.2s;
        }

        .btn-primary:hover {
            background: #3730a3;
        }
    </style>
</head>
<body>
<%
    Item item = (Item) request.getAttribute("item");
%>
<div class="container">
    <h1>Product Form</h1>
    <form id="productForm" autocomplete="off" novalidate action="ItemController?action=update" method="POST">
        <input type="hidden" name="id" value="<%=item.getId()%>">
        <div class="form-group">
            <label for="name">Product Name</label>
            <input type="text" id="name" name="name" value="<%=item.getName()%>" required placeholder="Enter product name" />
        </div>

        <div class="form-group">
            <label for="price">Price</label>
            <input type="number" id="price" name="price" value="<%=item.getPrice()%>" required placeholder="Enter price" />
        </div>

        <div class="form-group">
            <label for="total_number">Total Number</label>
            <input type="number" id="total_number" name="total_number" value="<%=item.getTotal_number()%>" required placeholder="Enter total quantity" />
        </div>

        <div class="actions">
            <button type="submit" class="btn-primary">Update Product</button>
        </div>
    </form>
</div>
</body>
</html>

