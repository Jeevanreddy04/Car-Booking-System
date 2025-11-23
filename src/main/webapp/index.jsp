<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
		<h1>Hii</h1>
		<%! int a =10; %><%!//it is used for decleration%>
		<%! int b =18; %>
			<%! public int sub(int a,int b){ 
		return a-b;
	} 
	%>
	<%! int [] arr ={2,5,2,5,1}; %>
	
	<h2>	<%= a + b %>
	<%!it is used for printing%>
	<br>
				<%= sub(10,5) %>
	</h2>
	<%
	int v = 9 ;
	int h = 9;
	int sum = a+b;
	%>
	<p> the sum of <%= v %> and <%= h %> is <%= sum %></p>

</body>
</html>