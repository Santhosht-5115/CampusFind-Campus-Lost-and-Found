<%@ page import="java.util.List" %>
<%@ page import="model.Match" %>

<!DOCTYPE html>

<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>My Matches</title>


    <link
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
        rel="stylesheet">


    <style>

     :root {
  --primary: #4f46e5;
  --primary-dark: #4338ca;
  --text-dark: #1e293b;
  --text-muted: #64748b;
}

body {
  background: linear-gradient(180deg, #eef0fd 0%, #ffffff 60%);
  font-family: -apple-system, "Segoe UI", Roboto, sans-serif;
  color: var(--text-dark);
}

/* Navbar */
.navbar {
  background: var(--primary) !important;
  padding: 1rem 0;
}

.navbar .btn-light {
  background: #fff;
  color: var(--primary);
  font-weight: 600;
  border-radius: 8px;
  border: none;
}

.navbar .btn-light:hover {
  background: #eef0fd;
}

/* Page heading */
h2.text-center {
  font-weight: 800;
  color: var(--text-dark);
  margin-bottom: 2rem !important;
}

/* Match card */
.match-card {
  border: none;
  border-radius: 16px;
  background: #ffffff;
}

.match-card h5 {
  font-weight: 700;
  color: var(--text-dark);
}

.match-card p {
  color: var(--text-muted);
  margin-bottom: 0.4rem;
}

.match-card p strong {
  color: var(--text-dark);
  font-weight: 600;
}

.match-card hr {
  border-top: 1px solid #e2e8f0;
  margin: 1.5rem 0;
}

/* Item images */
.item-image {
  width: 200px;
  height: 200px;
  object-fit: cover;
  border-radius: 12px;
  border: 1px solid #e2e8f0;
}

.no-image {
  width: 200px;
  height: 200px;
  border-radius: 12px;
  background-color: #eef0fd;
  display: flex;
  align-items: center;
  justify-content: center;
  color: var(--text-muted);
  margin: 0 auto;
}

/* Match score */
.score {
  font-size: 24px;
  font-weight: 800;
  color: var(--primary);
}

/* Badges */
.badge.bg-warning {
  background-color: #fbbf24 !important;
  border-radius: 6px;
  font-weight: 600;
  padding: 0.4em 0.8em;
}

.badge.bg-success {
  background-color: #22c55e !important;
  border-radius: 6px;
  font-weight: 600;
  padding: 0.4em 0.8em;
}

/* Buttons */
.btn-success {
  background: #22c55e;
  border-color: #22c55e;
  font-weight: 600;
  border-radius: 8px;
}

.btn-success:hover {
  background: #16a34a;
  border-color: #16a34a;
}

.btn-danger {
  background: #ef4444;
  border-color: #ef4444;
  font-weight: 600;
  border-radius: 8px;
}

.btn-danger:hover {
  background: #dc2626;
  border-color: #dc2626;
}

.btn-primary {
  background: var(--primary);
  border-color: var(--primary);
  font-weight: 600;
  border-radius: 8px;
}

.btn-primary:hover {
  background: var(--primary-dark);
  border-color: var(--primary-dark);
}

/* Contact box */
.contact-box {
  background-color: #eef0fd;
  padding: 20px;
  border-radius: 12px;
}

.contact-box h5 {
  font-weight: 700;
  color: var(--text-dark);
  margin-bottom: 1rem;
}

.contact-box p {
  color: var(--text-muted);
  margin-bottom: 0.5rem;
}

.contact-box p strong {
  color: var(--text-dark);
}

/* Alerts */
.alert-success {
  background-color: #ecfdf5;
  border: none;
  color: #16a34a;
  border-radius: 12px;
}

.alert-danger {
  background-color: #fef2f2;
  border: none;
  color: #dc2626;
  border-radius: 12px;
}

.alert-info {
  background-color: #eef0fd;
  border: none;
  color: var(--primary);
  font-weight: 600;
  border-radius: 12px;
  padding: 1.5rem;
}
    </style>

</head>


<body>


<!-- NAVBAR -->

<nav class="navbar navbar-dark bg-primary">

    <div class="container">


        <a class="navbar-brand"
           href="dashboard.jsp">

            Campus Lost and Found

        </a>


        <a href="dashboard.jsp"
           class="btn btn-light">

            Dashboard

        </a>


    </div>

</nav>


<!-- MAIN -->

<div class="container mt-5">


    <h2 class="text-center mb-4">

        My Possible Matches

    </h2>


<%

    List<Match> matches =
            (List<Match>)
            request.getAttribute("matches");


    if (matches != null &&
        !matches.isEmpty()) {


        for (Match match : matches) {

%>


<!-- MATCH CARD -->

<div class="card match-card shadow mb-4">


    <div class="card-body">


        <!-- ITEMS -->

        <div class="row text-center">


            <!-- LOST ITEM -->

            <div class="col-md-6">


                <h5 class="mb-3">

                    My Lost Item

                </h5>


                <%

                    if (match.getLostImagePath() != null &&
                        !match.getLostImagePath().isEmpty()) {

                %>


                    <img
                        src="<%= match.getLostImagePath() %>"
                        alt="Lost Item"
                        class="item-image">


                <%

                    } else {

                %>


                    <div class="no-image mx-auto">

                        No Image

                    </div>


                <%

                    }

                %>


                <p class="mt-3">

                    <strong>Item:</strong>

                    <%= match.getLostItemName() %>

                </p>


                <p>

                    <strong>Lost ID:</strong>

                    <%= match.getLostId() %>

                </p>


            </div>


            <!-- FOUND ITEM -->

            <div class="col-md-6">


                <h5 class="mb-3">

                    Found Item

                </h5>


                <%

                    if (match.getFoundImagePath() != null &&
                        !match.getFoundImagePath().isEmpty()) {

                %>


                    <img
                        src="<%= match.getFoundImagePath() %>"
                        alt="Found Item"
                        class="item-image">


                <%

                    } else {

                %>


                    <div class="no-image mx-auto">

                        No Image

                    </div>


                <%

                    }

                %>


                <p class="mt-3">

                    <strong>Item:</strong>

                    <%= match.getFoundItemName() %>

                </p>


                <p>

                    <strong>Found ID:</strong>

                    <%= match.getFoundId() %>

                </p>


            </div>


        </div>


        <hr>


        <!-- MATCH SCORE -->

        <div class="text-center">


            <p>

                <strong>
                    Match Score:
                </strong>


                <span class="score">

                    <%= match.getMatchScore() %> %

                </span>

            </p>


        </div>


<%

    boolean claimed =

            "CLAIMED".equals(
                match.getLostItemStatus()
            )

            &&

            "CLAIMED".equals(
                match.getFoundItemStatus()
            );

%>


<!-- CLAIMED -->

<%

    if (claimed) {

%>


    <div class="alert alert-success mt-4">


        <h5>

            Item Claimed

        </h5>


        <p class="mb-0">

            This lost and found item has
            been successfully claimed.

        </p>


    </div>


<%

    }


    else if (
            "PENDING".equals(
                match.getMatchStatus()
            )
    ) {

%>


    <!-- PENDING -->

    <div class="text-center mt-4">


        <p>

            <strong>
                Match Status:
            </strong>

            <span class="badge bg-warning text-dark">

                PENDING

            </span>

        </p>


        <p class="text-muted">

            Please verify the found item
            using the image above.

        </p>


        <a
            href="confirmMatch?matchId=<%= match.getMatchId() %>"
            class="btn btn-success me-2">

            Confirm Match

        </a>


        <a
            href="rejectMatch?matchId=<%= match.getMatchId() %>"
            class="btn btn-danger">

            Reject Match

        </a>


    </div>


<%

    }


    else if (
            "CONFIRMED".equals(
                match.getMatchStatus()
            )
    ) {

%>


    <!-- CONFIRMED -->

    <div class="text-center mt-4">


        <p>

            <strong>
                Match Status:
            </strong>

            <span class="badge bg-success">

                CONFIRMED

            </span>

        </p>


    </div>


    <!-- CONTACT DETAILS -->

    <div class="contact-box mt-4">


        <h5>

            Found User Contact Details

        </h5>


        <p>

            <strong>Name:</strong>

            <%= match.getFoundUserName() %>

        </p>


        <p>

            <strong>Email:</strong>

            <%= match.getFoundUserEmail() %>

        </p>


        <p>

            <strong>Phone:</strong>

            <%= match.getFoundUserPhone() %>

        </p>


        <p class="mt-3">

            Contact the found user to
            verify and collect your item.

        </p>


        <a
            href="claimMatch?matchId=<%= match.getMatchId() %>"
            class="btn btn-primary">

            Mark as Claimed

        </a>


    </div>


<%

    }


    else if (
            "REJECTED".equals(
                match.getMatchStatus()
            )
    ) {

%>


    <!-- REJECTED -->

    <div class="alert alert-danger mt-4">


        This match was rejected.


    </div>


<%

    }

%>


    </div>

</div>


<%

        }

    }

    else {

%>


<!-- NO MATCHES -->

<div class="alert alert-info text-center">


    No possible matches found for your
    lost items.


</div>


<%

    }

%>


</div>


</body>

</html>