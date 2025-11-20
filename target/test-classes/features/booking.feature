Feature: Users are allowed to do booking and view status
	
Scenario Outline:
To Verify the users are allowed to create booking
	Given prepare payload to create booking with "<firstname>" "<lastname>" <totalprice> "<depositpaid>" "<checkin>" "<checkout>" "<additionalneeds>"
	When using enpoint "/booking" and httpmethod "POST"
	Then get the bookingID
	Then validate the firstname and lastname from response
	Then validate the create booking schema "schemas\CreateBookingSchema.json"
	
Examples:
|firstname|lastname|totalprice|depositpaid|checkin|checkout|additionalneeds|
|San|andren|1000|true|23-07-07|23-07-07|Hall|
|Raj|Kendry|1000|true|23-07-07|23-07-07|Room|
