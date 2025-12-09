<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
         pageEncoding="ISO-8859-1" %>
<!doctype html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Payments</title>

<link rel="stylesheet"
      href="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css">

<style>
.inlineimage {
    max-width: 470px;
    margin-right: 8px;
    margin-left: 10px;
}
.images {
    display: inline-block;
    max-width: 98%;
    height: auto;
    width: 22%;
    margin: 1%;
    left: 20px;
    text-align: center;
}
</style>

<link rel="stylesheet" href="UserHome_Css.css">

</head>
<body>

<div class="hd">
    <h1>Card Payment Gateway</h1>
</div>

<header>
    <div class="home"><p class="menu"><a href="userhome">Home</a></p></div>
    <div class="home"><p class="menu"><a href="userviewtrainfwd">View Trains</a></p></div>
    <div class="home"><p class="menu"><a href="trainbwstnfwd">Trains BW Stations</a></p></div>
    <div class="home"><p class="menu"><a href="bookingdetails">Booking History</a></p></div>
    <div class="home"><p class="menu"><a href="fareenqfwd">Fare Enquiry</a></p></div>
    <div class="home"><p class="menu"><a href="useravailfwd">Seat Availability</a></p></div>
    <div class="home"><p class="menu"><a href="usersearchtrain">Search By TrainNo</a></p></div>
    <div class="home"><p class="menu"><a href="userprofile">Profile</a></p></div>
    <div class="home"><p class="menu"><a href="userlogout">Logout</a></p></div>
</header>

<!-- PAYMENT PANEL -->
<div class="container-fluid" style="position: fixed;">
    <div class="row">
        <div class="col-xs-12 col-md-5 col-md-offset-3">
            <div class="panel panel-default">

                <!-- CARD LOGOS -->
                <div class="panel-heading">
                    <div class="inlineimage">
                        <img class="img-responsive images"
                             src="https://cdn0.iconfinder.com/data/icons/credit-card-debit-card-payment-PNG/128/Mastercard-Curved.png">
                        <img class="img-responsive images"
                             src="https://cdn0.iconfinder.com/data/icons/credit-card-debit-card-payment-PNG/128/Discover-Curved.png">
                        <img class="img-responsive images"
                             src="https://cdn0.iconfinder.com/data/icons/credit-card-debit-card-payment-PNG/128/Paypal-Curved.png">
                        <img class="img-responsive images"
                             src="https://cdn0.iconfinder.com/data/icons/credit-card-debit-card-payment-PNG/128/American-Express-Curved.png">
                    </div>
                </div>

                <!-- PAYMENT FORM -->
                <form role="form" action="booktrains" method="post">
                    <div class="panel-body">

                        <!-- Card Number -->
                        <div class="row">
                            <div class="col-xs-12">
                                <div class="form-group">
                                    <label>CARD NUMBER</label>
                                    <div class="input-group">
                                        <input type="tel" class="form-control"
                                               placeholder="Valid Card Number" required/>
                                        <span class="input-group-addon">
                                            <span class="fa fa-credit-card"></span>
                                        </span>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- Expiration + CVV -->
                        <div class="row">
                            <div class="col-xs-7 col-md-7">
                                <div class="form-group">
                                    <label>EXPIRATION DATE</label>
                                    <input type="tel" class="form-control" placeholder="MM / YY" required/>
                                </div>
                            </div>

                            <div class="col-xs-5 col-md-5 pull-right">
                                <div class="form-group">
                                    <label>CVV</label>
                                    <input type="tel" class="form-control" placeholder="CVC" required/>
                                </div>
                            </div>
                        </div>

                        <!-- Card Owner -->
                        <div class="row">
                            <div class="col-xs-12">
                                <div class="form-group">
                                    <label>CARD OWNER</label>
                                    <input type="text" class="form-control"
                                           placeholder="Card Owner Name" required/>
                                </div>
                            </div>
                        </div>

                        <!-- 🔥 MANDATORY Hidden Inputs (Fixes your DATE problem) -->
                        <input type="hidden" name="trainnumber" value="${trainnumber}">
                        <input type="hidden" name="seats" value="${seats}">
                        <input type="hidden" name="journeydate" value="${journeydate}">
                        <input type="hidden" name="class" value="${class}">
						<input type="hidden" name="berth" value="${berth}">

                    </div>

                    <div class="panel-footer">
                        <div class="row">
                            <div class="col-xs-12">
                                <input type="submit"
                                       value="Confirm Payment"
                                       class="btn btn-success btn-lg btn-block" />
                            </div>
                        </div>
                    </div>
                </form>

            </div>
        </div>
    </div>
</div>

</body>

<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/js/bootstrap.min.js"></script>

</html>
