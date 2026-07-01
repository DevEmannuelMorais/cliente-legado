<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html" %>

<html>
<head>
  <title>Formulario Cliente</title>
</head>
<body>
<h1>Formulario Cliente</h1>

<html:form action="/cliente">
  <html:hidden property="id" />

  <p>
    Nome:
    <html:text property="nome" />
  </p>

  <p>
    CPF:
    <html:text property="cpf" />
  </p>

  <p>
    Status:
    <html:text property="status" />
  </p>

  <html:submit property="metodo" value="salvar" />
</html:form>

<br />

<a href="cliente.do?metodo=listar">Voltar</a>
</body>
</html>