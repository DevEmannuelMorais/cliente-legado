<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean" %>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic" %>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html" %>

<html>
<head>
    <title>Clientes</title>
</head>
<body>
<h1>Lista de Clientes</h1>

<logic:present name="mensagem">
    <p>
        <bean:write name="mensagem" />
    </p>
</logic:present>

<html:link page="/cliente.do?metodo=novo">
    Novo Cliente
</html:link>

<br />
<br />

<table border="1" cellpadding="8">
    <thead>
    <tr>
        <th>ID</th>
        <th>Nome</th>
        <th>CPF</th>
        <th>Status</th>
        <th>Acoes</th>
    </tr>
    </thead>

    <tbody>
    <logic:iterate name="clientes" id="cliente">
        <bean:define id="idCliente" name="cliente" property="id" />

        <tr>
            <td>
                <bean:write name="cliente" property="id" />
            </td>
            <td>
                <bean:write name="cliente" property="nome" />
            </td>
            <td>
                <bean:write name="cliente" property="cpf" />
            </td>
            <td>
                <bean:write name="cliente" property="status" />
            </td>
            <td>
                <html:link page="/cliente.do?metodo=editar" paramId="id" paramName="idCliente">
                    Editar
                </html:link>

                |

                <html:link page="/cliente.do?metodo=excluir" paramId="id" paramName="idCliente">
                    Excluir
                </html:link>
            </td>
        </tr>
    </logic:iterate>
    </tbody>
</table>
</body>
</html>