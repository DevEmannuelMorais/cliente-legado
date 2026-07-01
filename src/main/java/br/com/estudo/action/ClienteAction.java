package br.com.estudo.action;

import br.com.estudo.form.ClienteForm;
import br.com.estudo.model.Cliente;
import br.com.estudo.service.ClienteService;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

public class ClienteAction extends DispatchAction {

    private static final Log LOGGER = LogFactory.getLog(ClienteAction.class);

    private final ClienteService clienteService = new ClienteService();

    public ActionForward listar(
            final ActionMapping mapping,
            final ActionForm form,
            final HttpServletRequest request,
            final HttpServletResponse response
    ) {
        try {
            final List<Cliente> clientes = clienteService.listarClientes();

            request.setAttribute("clientes", clientes);

            return mapping.findForward("listar");
        } catch (Exception exception) {
            return tratarErro(mapping, request, exception, "listar");
        }
    }

    public ActionForward novo(
            final ActionMapping mapping,
            final ActionForm form,
            final HttpServletRequest request,
            final HttpServletResponse response
    ) {
        return mapping.findForward("formulario");
    }

    public ActionForward editar(
            final ActionMapping mapping,
            final ActionForm form,
            final HttpServletRequest request,
            final HttpServletResponse response
    ) {
        try {
            final ClienteForm clienteForm = (ClienteForm) form;
            final Cliente cliente = clienteService.buscarClientePorId(clienteForm.getId());

            clienteForm.setId(cliente.getId());
            clienteForm.setNome(cliente.getNome());
            clienteForm.setCpf(cliente.getCpf());
            clienteForm.setStatus(cliente.getStatus());

            return mapping.findForward("formulario");
        } catch (Exception exception) {
            return tratarErro(mapping, request, exception, "editar");
        }
    }

    public ActionForward salvar(
            final ActionMapping mapping,
            final ActionForm form,
            final HttpServletRequest request,
            final HttpServletResponse response
    ) {
        try {
            final ClienteForm clienteForm = (ClienteForm) form;
            final Cliente cliente = montarCliente(clienteForm);

            clienteService.salvarCliente(cliente);

            request.setAttribute("mensagem", "Cliente salvo com sucesso.");

            return listar(mapping, form, request, response);
        } catch (Exception exception) {
            return tratarErro(mapping, request, exception, "salvar");
        }
    }

    public ActionForward excluir(
            final ActionMapping mapping,
            final ActionForm form,
            final HttpServletRequest request,
            final HttpServletResponse response
    ) {
        try {
            final ClienteForm clienteForm = (ClienteForm) form;

            clienteService.excluirCliente(clienteForm.getId());

            request.setAttribute("mensagem", "Cliente excluído com sucesso.");

            return listar(mapping, form, request, response);
        } catch (Exception exception) {
            return tratarErro(mapping, request, exception, "excluir");
        }
    }

    private Cliente montarCliente(final ClienteForm clienteForm) {
        final Cliente cliente = new Cliente();

        cliente.setId(clienteForm.getId());
        cliente.setNome(clienteForm.getNome());
        cliente.setCpf(clienteForm.getCpf());
        cliente.setStatus(clienteForm.getStatus());

        return cliente;
    }

    private ActionForward tratarErro(
            final ActionMapping mapping,
            final HttpServletRequest request,
            final Exception exception,
            final String metodo
    ) {
        LOGGER.error(montarMensagemLog(metodo, exception), exception);

        request.setAttribute("mensagemErro", "Não foi possível processar sua solicitação. Tente novamente mais tarde.");

        return mapping.findForward("erro");
    }

    private String montarMensagemLog(final String metodo, final Exception exception) {
        final StringBuilder mensagem = new StringBuilder();

        mensagem.append("[ERRO]");
        mensagem.append("[Classe=ClienteAction]");
        mensagem.append("[Metodo=").append(metodo).append("]");
        mensagem.append("[Mensagem=").append(exception.getMessage()).append("]");

        if (exception.getCause() != null) {
            mensagem.append("[Causa=").append(exception.getCause().getMessage()).append("]");
        }

        return mensagem.toString();
    }
}