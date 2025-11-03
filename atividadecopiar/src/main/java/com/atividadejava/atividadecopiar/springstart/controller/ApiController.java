package com.atividadejava.atividadecopiar.springstart.controller;

import com.atividadejava.atividadecopiar.springstart.cliente.Cliente;
import com.atividadejava.atividadecopiar.springstart.produto.Produto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/")
public class ApiController {
    @GetMapping("/api")
    public Map<String, Object>raiz(){
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("mensagem", "Bem-vindo à API de Cliente e Produtos! ✅");
        resposta.put("versao", "1.0.0");
        resposta.put("descricao", "API REST com Spring Boot");
        
        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("Info", "GET /");
        endpoints.put("1 Cliente", "GET /cliente");
        endpoints.put("Vários Clientes", "GET /clientes");
        endpoints.put("1 Produto", "GET /produto");
        endpoints.put("Vários Produtos", "GET /produtos");
        endpoints.put("Tudo Junto", "GET /dados");
        endpoints.put("Clientes por faixa etária", "GET /clientes-maiores-30");
        endpoints.put("Produtos baratos", "GET /produtos-baratos");
        
        resposta.put("endpoints", endpoints);
        resposta.put("status", "🟢 Online");
        
        return resposta;

        
    }

    @GetMapping("/cliente")
    public Cliente obterCliente() {
        return new Cliente("João Silva", 28, "joao@email.com", "(11) 98765-4321");
    }

    @GetMapping("/clientes")
    public List<Cliente> obterClientes() {
        List<Cliente> clientes = new ArrayList<>();
        clientes.add(new Cliente("João Silva", 28, "joao@email.com", "(11) 98765-4321"));
        clientes.add(new Cliente("Maria Santos", 35, "maria@email.com", "(11) 98765-4322"));
        clientes.add(new Cliente("Pedro Oliveira", 42, "pedro@email.com", "(11) 98765-4323"));
        clientes.add(new Cliente("Ana Costa", 31, "ana@email.com", "(11) 98765-4324"));
        clientes.add(new Cliente("Carlos Mendes", 25, "carlos@email.com", "(11) 98765-4325"));
        clientes.add(new Cliente("Juliana Pereira", 38, "juliana@email.com", "(11) 98765-4326"));
        clientes.add(new Cliente("Roberto Ferreira", 55, "roberto@email.com", "(11) 98765-4327"));
        clientes.add(new Cliente("Fernanda Lima", 29, "fernanda@email.com", "(11) 98765-4328"));
        clientes.add(new Cliente("Lucas Rocha", 23, "lucas@email.com", "(11) 98765-4329"));
        clientes.add(new Cliente("Patricia Gomes", 44, "patricia@email.com", "(11) 98765-4330"));
        return clientes;
    }

    @GetMapping("/produto")
    public Produto obterProduto() {
        return new Produto("Notebook Dell", 3500.00, "Notebook Dell Inspiron com processador Intel Core i5, 8GB RAM, SSD 256GB");
    }

    @GetMapping("/produtos")
    public List<Produto> obterProdutos() {
        List<Produto> produtos = new ArrayList<>();
        
        // Notebooks
        produtos.add(new Produto("Notebook Dell Inspiron 15", 3500.00, "Processador Intel Core i5, 8GB RAM, SSD 256GB"));
        produtos.add(new Produto("Notebook Lenovo IdeaPad", 2800.00, "Processador AMD Ryzen 5, 8GB RAM, SSD 512GB"));
        produtos.add(new Produto("Notebook HP Pavilion", 3200.00, "Processador Intel Core i7, 16GB RAM, SSD 512GB"));
        produtos.add(new Produto("Notebook ASUS VivoBook", 2600.00, "Processador Intel Core i3, 8GB RAM, SSD 256GB"));
        
        // Periféricos
        produtos.add(new Produto("Mouse Logitech MX Master", 350.00, "Mouse sem fio de alta precisão com rolagem inteligente"));
        produtos.add(new Produto("Mouse Razer DeathAdder", 280.00, "Mouse gamer com sensor óptico de 16.000 DPI"));
        produtos.add(new Produto("Teclado Mecânico RGB", 450.00, "Teclado mecânico com switches Cherry MX e iluminação RGB"));
        produtos.add(new Produto("Teclado Bluetooth Wireless", 180.00, "Teclado sem fio com conexão Bluetooth e bateria de longa duração"));
        
        // Monitores
        produtos.add(new Produto("Monitor LG 24 polegadas", 900.00, "Monitor Full HD IPS com taxa de atualização de 75Hz"));
        produtos.add(new Produto("Monitor Dell 27 polegadas 144Hz", 1400.00, "Monitor gaming com 1ms de tempo de resposta e G-Sync"));
        produtos.add(new Produto("Monitor Samsung 32 polegadas 4K", 2200.00, "Monitor 4K UHD com HDR e calibração de cores"));
        produtos.add(new Produto("Monitor ASUS Curvo 34\"", 2800.00, "Monitor ultrawide curvo com resolução 3440x1440"));
        
        // Webcams e Áudio
        produtos.add(new Produto("Webcam Logitech C920", 380.00, "Webcam Full HD 1080p com microfone duplo"));
        produtos.add(new Produto("Headset HyperX Cloud Flight", 650.00, "Headset sem fio com áudio surround 7.1"));
        produtos.add(new Produto("Microfone Blue Yeti", 520.00, "Microfone USB profissional com 4 padrões de captação"));
        produtos.add(new Produto("Alto-falante JBL Bluetooth", 250.00, "Caixa de som portátil à prova d'água"));
        
        // Acessórios
        produtos.add(new Produto("Mousepad XL Gamer", 120.00, "Mousepad extra grande 900x400mm com superfície de tecido"));
        produtos.add(new Produto("Hub USB-C 7 em 1", 280.00, "Hub com portas HDMI, USB 3.0, leitor de cartão SD"));
        produtos.add(new Produto("Webcam anel de luz LED", 180.00, "Anel de luz com 3 temperaturas de cor e 10 níveis de brilho"));
        produtos.add(new Produto("Suporte para notebook", 90.00, "Suporte ergonômico ajustável em alumínio"));
        
        return produtos;
    }

    @GetMapping("/dados")
    public Map<String, Object> obterTodosDados() {
        Map<String, Object> dados = new HashMap<>();
        
        List<Cliente> clientes = obterClientes();
        List<Produto> produtos = obterProdutos();
        
        dados.put("clientes", clientes);
        dados.put("produtos", produtos);
        dados.put("totalClientes", clientes.size());
        dados.put("totalProdutos", produtos.size());
        dados.put("status", "Dados carregados com sucesso");
        
        return dados;
    }

    @GetMapping("/clientes-maiores-30")
    public Map<String, Object> obterClientesMaiores30() {
        List<Cliente> todos = obterClientes();
        List<Cliente> maiores30 = new ArrayList<>();
        
        for (Cliente cliente : todos) {
            if (cliente.getIdade() > 30) {
                maiores30.add(cliente);
            }
        }
        
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("totalEncontrados", maiores30.size());
        resultado.put("clientes", maiores30);
        
        return resultado;
    }

     @GetMapping("/produtos-baratos")
    public Map<String, Object> obterProdutosBaratos() {
        List<Produto> todos = obterProdutos();
        List<Produto> baratos = new ArrayList<>();
        
        for (Produto produto : todos) {
            if (produto.getPreco() < 500) {
                baratos.add(produto);
            }
        }
        
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("totalEncontrados", baratos.size());
        resultado.put("faixaPreco", "Menor que R$ 500");
        resultado.put("produtos", baratos);
        
        return resultado;
    }

    @GetMapping("/estatisticas")
    public Map<String, Object> obterEstatisticas() {
        List<Cliente> clientes = obterClientes();
        List<Produto> produtos = obterProdutos();
        
        double precoMedio = 0;
        double precoMaximo = 0;
        double precoMinimo = Double.MAX_VALUE;
        
        for (Produto p : produtos) {
            precoMedio += p.getPreco();
            if (p.getPreco() > precoMaximo) precoMaximo = p.getPreco();
            if (p.getPreco() < precoMinimo) precoMinimo = p.getPreco();
        }
        precoMedio = precoMedio / produtos.size();
        
        int idadeMedia = 0;
        for (Cliente c : clientes) {
            idadeMedia += c.getIdade();
        }
        idadeMedia = idadeMedia / clientes.size();
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalClientes", clientes.size());
        stats.put("idadeMedia", idadeMedia);
        stats.put("totalProdutos", produtos.size());
        stats.put("precoMedio", String.format("R$ %.2f", precoMedio));
        stats.put("precoMaximo", String.format("R$ %.2f", precoMaximo));
        stats.put("precoMinimo", String.format("R$ %.2f", precoMinimo));
        
        return stats;
    }

}
