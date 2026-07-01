<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean" %>

<html>
<head>
  <title>Erro</title>
</head>
<body>
<h1>Erro ao processar solicitação</h1>

<p>
  <bean:write name="mensagemErro" />
</p>

<a href="cliente.do?metodo=listar">Voltar</a>
</body>
</html>