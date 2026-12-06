<%@ page import="model.User" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("login.html");
        return;
    }
%>

<!DOCTYPE html>

<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Campus Lost and Found - Dashboard</title>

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

  background: #ffffff !important;

  box-shadow: 0 1px 3px rgba(0,0,0,0.06);

  padding: 1rem 0;

}

.navbar-brand {

  color: var(--primary) !important;

  font-weight: 800;

  font-size: 1.5rem;

}

.navbar .btn-light {

  background: var(--primary);

  color: #fff;

  font-weight: 600;

  border: none;

  border-radius: 8px;

  padding: 0.5rem 1.25rem;

}

.navbar .btn-light:hover {

  background: var(--primary-dark);

  color: #fff;

}

/* Dashboard title */

.dashboard-title {

  font-weight: 800;

  font-size: 2.25rem;

  margin: 3rem 0 2.5rem;

  color: var(--text-dark);

}

/* Cards */

.dashboard-card {

  background: #ffffff;

  border: none;

  border-radius: 16px;

  transition: transform 0.2s ease, box-shadow 0.2s ease;

}

.dashboard-card:hover {

  transform: translateY(-6px);

  box-shadow: 0 12px 24px rgba(79, 70, 229, 0.15) !important;

}

.dashboard-card .card-icon {

  display: inline-block;

  background: #eef0fd;

  color: var(--primary);

  font-weight: 700;

  font-size: 0.8rem;

  letter-spacing: 0.05em;

  padding: 0.4rem 1rem;

  border-radius: 999px;

  margin-bottom: 1rem;

}

.dashboard-card h4 {

  font-weight: 700;

  margin-bottom: 0.5rem;

}

.dashboard-card p {

  color: var(--text-muted);

  font-size: 0.95rem;

  margin-bottom: 1.5rem;

}

.dashboard-card .btn {

  border-radius: 8px;

  font-weight: 600;

  padding: 0.6rem 1.5rem;

}

.dashboard-card .btn-primary {

  background: var(--primary);

  border-color: var(--primary);

}

.dashboard-card .btn-primary:hover {

  background: var(--primary-dark);

  border-color: var(--primary-dark);

}

</style>

</head>

<body>

    <!-- Navbar -->

    <nav class="navbar navbar-dark bg-primary">

        <div class="container">

            <a class="navbar-brand" href="dashboard.jsp">

                Campus Lost and Found

            </a>

            <a href="logout" class="btn btn-light">

                Logout

            </a>

        </div>

    </nav>


    <!-- Welcome Username -->

    <div class="container mt-4">

    <h4 class="text-center">
        Welcome, <%= user.getName() %>!
    </h4>

</div>



    <!-- Dashboard -->

    <div class="container">

        <h2 class="text-center dashboard-title">

            Campus Lost and Found Dashboard

        </h2>



        <div class="row g-4">



            <!-- Report Lost -->

            <div class="col-md-4">

                <div class="card dashboard-card shadow text-center p-4">

                    <div class="card-body">

                        <div class="card-icon">

                            LOST

                        </div>

                        <h4>

                            Report Lost Item

                        </h4>

                        <p>

                            Report an item that you have lost.

                        </p>

                        <a href="report-lost.html"

                           class="btn btn-primary">

                            Report Lost

                        </a>

                    </div>

                </div>

            </div>



            <!-- Report Found -->

            <div class="col-md-4">

                <div class="card dashboard-card shadow text-center p-4">

                    <div class="card-body">

                        <div class="card-icon">

                            FOUND

                        </div>

                        <h4>

                            Report Found Item

                        </h4>

                        <p>

                            Report an item that you have found.

                        </p>

                        <a href="report-found.html"

                           class="btn btn-success">

                            Report Found

                        </a>

                    </div>

                </div>

            </div>



            <!-- My Lost Items -->

            <div class="col-md-4">

                <div class="card dashboard-card shadow text-center p-4">

                    <div class="card-body">

                        <div class="card-icon">

                            MY LOST

                        </div>

                        <h4>

                            My Lost Items

                        </h4>

                        <p>

                            View only the lost items reported by you.

                        </p>

                        <a href="myLostItems"

                           class="btn btn-warning">

                            My Lost Items

                        </a>

                    </div>

                </div>

            </div>



            <!-- My Found Items -->

            <div class="col-md-4">

                <div class="card dashboard-card shadow text-center p-4">

                    <div class="card-body">

                        <div class="card-icon">

                            MY FOUND

                        </div>

                        <h4>

                            My Found Items

                        </h4>

                        <p>

                            View only the found items reported by you.

                        </p>

                        <a href="myFoundItems"

                           class="btn btn-info">

                            My Found Items

                        </a>

                    </div>

                </div>

            </div>



            <!-- My Matches -->

            <div class="col-md-4">

                <div class="card dashboard-card shadow text-center p-4">

                    <div class="card-body">

                        <div class="card-icon">

                            MATCHES

                        </div>

                        <h4>

                            My Matches

                        </h4>

                        <p>

                            View possible matches for your lost items.

                        </p>

                        <a href="matches"

                           class="btn btn-primary">

                            View My Matches

                        </a>

                    </div>

                </div>

            </div>



        </div>

    </div>



    <script

        src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">

    </script>

</body>

</html>