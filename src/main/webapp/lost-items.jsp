<%@ page import="java.util.List" %>
<%@ page import="model.LostItem" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>Lost Items</title>

    <link
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
        rel="stylesheet">
        
          <link rel="stylesheet"
          href="/CampusLostAndFind/style.css">

</head>

<body>

<div class="container mt-5">

    <h2 class="text-center mb-4">
        Lost Items
    </h2>

    <div class="row">

        <%
            List<LostItem> lostItems =
                (List<LostItem>) request.getAttribute("lostItems");

            if (lostItems != null && !lostItems.isEmpty()) {

                for (LostItem item : lostItems) {
        %>

        <div class="col-md-4 mb-4">

            <div class="card shadow">

                <div class="card-body">

                    <h5 class="card-title">
                        <%= item.getItemName() %>
                    </h5>

                    <p>
                        <strong>Category:</strong>
                        <%= item.getCategory() %>
                    </p>

                    <p>
                        <strong>Brand:</strong>
                        <%= item.getBrand() %>
                    </p>

                    <p>
                        <strong>Color:</strong>
                        <%= item.getColor() %>
                    </p>

                    <p>
                        <strong>Location:</strong>
                        <%= item.getLostLocation() %>
                    </p>

                    <p>
                        <strong>Date:</strong>
                        <%= item.getLostDate() %>
                    </p>

                    <p>
                        <strong>Description:</strong>
                        <%= item.getDescription() %>
                    </p>

                    <p>
                        <strong>Status:</strong>
                        <%= item.getStatus() %>
                    </p>

                </div>

            </div>

        </div>

        <%
                }

            } else {
        %>

        <div class="alert alert-info text-center">
            No lost items found.
        </div>

        <%
            }
        %>

    </div>

</div>

</body>

</html>