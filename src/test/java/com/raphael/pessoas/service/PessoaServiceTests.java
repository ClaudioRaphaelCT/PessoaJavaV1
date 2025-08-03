package com.raphael.pessoas.service;

import com.raphael.pessoas.pessoa.dto.GlobalPessoaResponse;
import com.raphael.pessoas.pessoa.dto.PessoaRequest;
import com.raphael.pessoas.pessoa.dto.PessoaResponse;
import com.raphael.pessoas.pessoa.mappers.PessoaMappers;
import com.raphael.pessoas.pessoa.model.Pessoa;
import com.raphael.pessoas.pessoa.repository.PessoaRepository;
import com.raphael.pessoas.pessoa.service.PessoaService;
import com.raphael.pessoas.pessoa.utils.MessagesResponses;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PessoaServiceTests {
    private final LocalDateTime dateTime = LocalDateTime
            .of(2025, 7, 10, 5, 0, 0);
    @Mock
    private PessoaRepository repository;
    @Mock
    private PessoaMappers mappers;
    @Mock
    private MessagesResponses messagesResponses;
    @InjectMocks
    private PessoaService service;
    // Parametros usados no INSERIR
    private Pessoa pessoa;
    private Pessoa pessoaSemID;
    private PessoaRequest pessoaRequest;
    private PessoaResponse pessoaResponse;
    private GlobalPessoaResponse<PessoaResponse> globalPessoaResponse;

    //Parametros usados no BUSCAR TODOS
    private Pessoa pessoa2;
    private PessoaResponse pessoa2Response;
    private List<Pessoa> pessoaList;
    private List<PessoaResponse> pessoaResponseList;
    private GlobalPessoaResponse<List<PessoaResponse>> listGlobalPessoaResponse;


    // Mockar os dados manualmente.
    @BeforeEach
    void setUp() {
        // INSERIR
        pessoa = Pessoa.builder().id(1L).dataCriacao(dateTime).nome("Teste").idade(31).build();
        pessoaSemID = Pessoa.builder().nome("Teste").idade(31).build();
        pessoaRequest = new PessoaRequest("Teste", 31);
        pessoaResponse = new PessoaResponse(1L, dateTime, "Teste", 31);
        globalPessoaResponse = new GlobalPessoaResponse<>(
                dateTime,
                "Pessoa inserida na base de dados com sucesso.",
                pessoaResponse
        );

        // Buscar TODOS
        pessoa2 = Pessoa.builder().id(2L).dataCriacao(dateTime).nome("Teste2").idade(30).build();
        pessoa2Response = new PessoaResponse(2L, dateTime, "Teste2", 30);
        pessoaList = List.of(pessoa, pessoa2);
        pessoaResponseList = List.of(pessoaResponse, pessoa2Response);
        listGlobalPessoaResponse = new GlobalPessoaResponse<>(
                dateTime,
                "Requisicao para visualizar todas as pessoas realizada com sucesso.",
                pessoaResponseList
        );

    }

    @Test
    @DisplayName("O teste deve inserir uma PESSOA e retornar SUCESSO")
    void deveInserirUmaPessoaRetornarSucesso() {
        when(mappers.toEntity(pessoaRequest)).thenReturn(pessoaSemID);
        when(repository.save(pessoaSemID)).thenReturn(pessoa);
        when(mappers.toDTO(pessoa)).thenReturn(pessoaResponse);
        when(messagesResponses.inserirSucesso(pessoaResponse)).thenReturn(globalPessoaResponse);

        GlobalPessoaResponse<PessoaResponse> novaGlobalResponse = service.inserir(pessoaRequest);

        // Verificações
        verify(mappers).toEntity(pessoaRequest);
        verify(repository).save(pessoaSemID);
        verify(mappers).toDTO(pessoa);
        verify(messagesResponses).inserirSucesso(pessoaResponse);

        //Validações
        assertNotNull(novaGlobalResponse, "O resultado não pode ser nulo.");
        assertEquals(globalPessoaResponse.mensagem(), novaGlobalResponse.mensagem()
                , "Os resultados não podem ser diferentes");
        assertEquals("Pessoa inserida na base de dados com sucesso.", novaGlobalResponse.mensagem(),
                "Os resultados da mensagem são diferentes.");

    }

    @Test
    @DisplayName("O teste deve buscar TODOS e retornar SUCESSO.")
    void deveBuscarTodosRetornarSucesso() {
        when(repository.findAll()).thenReturn(pessoaList);
        when(mappers.toDTOList(pessoaList)).thenReturn(pessoaResponseList);
        when(messagesResponses.buscarTodasPessoas(pessoaResponseList)).thenReturn(listGlobalPessoaResponse);

        GlobalPessoaResponse<List<PessoaResponse>> result = service.buscarTodas();

        verify(repository).findAll();
        verify(mappers).toDTOList(pessoaList);
        verify(messagesResponses).buscarTodasPessoas(pessoaResponseList);

        assertNotNull(result, "O resultado não pode ser nulo.");
        assertEquals(listGlobalPessoaResponse.mensagem(), result.mensagem(), "as mensagens devem ser iguais.");
        assertEquals(listGlobalPessoaResponse.dados(), result.dados(), "Os dados devem ser iguais.");
    }

    @Test
    @DisplayName("Deve buscar UMA PESSOA e retornar SUCESSO.")
    void deveBuscarUmaPessoaRetornarSucesso() {
        Long id = 1L;

        GlobalPessoaResponse<PessoaResponse> pessoaResponseId = new GlobalPessoaResponse<>(
                dateTime,
                "Requisicao para visualizar pessoa id #" + id + ", realizada com sucesso.",
                pessoaResponse
        );

        when(repository.findById(id)).thenReturn(Optional.of(pessoa));
        when(mappers.toDTO(pessoa)).thenReturn(pessoaResponse);
        when(messagesResponses.buscarPessoaId(pessoaResponse, id)).thenReturn(pessoaResponseId);

        GlobalPessoaResponse<PessoaResponse> resultId = service.buscarId(id);

        verify(repository).findById(id);
        verify(mappers).toDTO(pessoa);
        verify(messagesResponses).buscarPessoaId(pessoaResponse, id);

        assertNotNull(resultId);
        assertEquals(pessoaResponseId.mensagem(), resultId.mensagem(), "As mensagens não são iguais.");
        assertEquals(pessoaResponseId.dados(), resultId.dados(), "Os dados retornados não são iguais.");
    }

    @Test
    @DisplayName("Deve excluir UMA PESSOA e retornar SUCESSO")
    void deveExcluirUmaPessoaRetornarSucesso() {
        Long idExcluir = 1L;

        GlobalPessoaResponse<Void> pessoaResponseExcluir = new GlobalPessoaResponse<>(
                dateTime,
                "Requisicao para excluir pessoa com id #" + idExcluir + ", realizada com sucesso.",
                null
        );

        // Mocka o comportamento do repository para que encontre a pessoa
        when(repository.findById(idExcluir)).thenReturn(Optional.of(pessoa));
        // Mocka o comportamento do repository.deleteById, que não retorna nada
        doNothing().when(repository).deleteById(idExcluir);
        // Mocka o comportamento do messagesResponses para retornar a resposta de sucesso
        when(messagesResponses.excluirPessoaId(idExcluir)).thenReturn(pessoaResponseExcluir);

        // Chama o método do serviço
        GlobalPessoaResponse<Void> resultExcluir = service.excluirId(idExcluir);

        // Verifica se os métodos mockados foram chamados
        verify(repository).findById(idExcluir);
        verify(repository).deleteById(idExcluir);
        verify(messagesResponses).excluirPessoaId(idExcluir);

        // Valida o resultado retornado pelo serviço
        assertNotNull(resultExcluir, "O resultado não pode ser nulo.");
        assertEquals(pessoaResponseExcluir.mensagem(), resultExcluir.mensagem(),
                "Os retornos das mensagens devem ser iguais.");
        assertEquals(pessoaResponseExcluir.dados(), resultExcluir.dados(),
                "Os dados da resposta devem ser nulos.");
    }

    @Test
    @DisplayName("Deve ATUALIZAR uma pessoa e retornar SUCESSO.")
    void deveAtualizarPessoaRetornarSucesso() {
        Long idAtualizar = 1L;
        PessoaRequest requestAtualizar = new PessoaRequest("Pessoa Atualizada", 41);
        Pessoa pessoaOriginal = Pessoa.builder()
                .id(pessoa.getId())
                .dataCriacao(pessoa.getDataCriacao())
                .nome(pessoa.getNome())
                .idade(pessoa.getIdade())
                .build();

        Pessoa pessoaAtualizada = Pessoa.builder()
                .id(pessoa.getId())
                .dataCriacao(pessoa.getDataCriacao())
                .nome(pessoa.getNome())
                .idade(pessoa.getIdade())
                .build();


        GlobalPessoaResponse<Void> responseAtualizar = new GlobalPessoaResponse<>(
                dateTime,
                "Requisicao para excluir pessoa com id #" + idAtualizar + ", realizada com sucesso.",
                null
        );

        when(repository.findById(idAtualizar)).thenReturn(Optional.of(pessoaOriginal));
        when(repository.save(any(Pessoa.class))).thenReturn(pessoaAtualizada);
        when(messagesResponses.atualizarPessoaId(idAtualizar)).thenReturn(responseAtualizar);

        GlobalPessoaResponse<Void> resultAtualizar = service.atualizar(idAtualizar, requestAtualizar);

        verify(repository).findById(idAtualizar);
        verify(repository).save(any(Pessoa.class));
        verify(messagesResponses).atualizarPessoaId(idAtualizar);

        assertNotNull(resultAtualizar, "O resultado não pode retornar nulo.");
        assertEquals(responseAtualizar.mensagem(), resultAtualizar.mensagem(),
                "O retorno das mensagens não podem ser diferentes.");
    }

    @Test
    @DisplayName("Deve lançar uma EXCEPTION quando não encontrar o ID")
    void deveRetornarExceptionQuandoNaoEcontrarId() {
        Long idEx = 999L;

        when(repository.findById(idEx)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> service.excluirId(idEx),
                "Uma exceção deve ser lançada para um ID inexistente.");

        verify(repository).findById(idEx);
        verify(repository, never()).deleteById(any(Long.class));
        verify(messagesResponses, never()).excluirPessoaId(any(Long.class));
    }
}

