package mock;


import dao.AccountDAO;
import models.Account;

import java.util.ArrayList;
import java.util.List;

public class ImplAccountDAO implements AccountDAO {

    List<Account> accounts;

    public ImplAccountDAO() {
        // Criando o ArrayList para armazenar as contas
        accounts = new ArrayList<>();

        // Criando 20 instâncias de exemplo
        accounts.add(new Account(1, "João Silva", "1001-1", 1500.00));
        accounts.add(new Account(2, "Maria Santos", "1002-2", 2500.50));
        accounts.add(new Account(3, "Pedro Oliveira", "1003-3", 3200.75));
        accounts.add(new Account(4, "Ana Souza", "1004-4", 1800.00));
        accounts.add(new Account(5, "Carlos Lima", "1005-5", 4200.30));
        accounts.add(new Account(6, "Fernanda Costa", "1006-6", 2750.00));
        accounts.add(new Account(7, "Ricardo Alves", "1007-7", 5100.80));
        accounts.add(new Account(8, "Juliana Pereira", "1008-8", 1950.25));
        accounts.add(new Account(9, "Marcos Rodrigues", "1009-9", 3350.60));
        accounts.add(new Account(10, "Patrícia Ferreira", "1010-0", 4680.90));
        accounts.add(new Account(11, "Luciano Gomes", "1011-1", 2890.40));
        accounts.add(new Account(12, "Cristina Martins", "1012-2", 3720.15));
        accounts.add(new Account(13, "Roberto Barbosa", "1013-3", 1950.00));
        accounts.add(new Account(14, "Tatiana Rocha", "1014-4", 5240.70));
        accounts.add(new Account(15, "Eduardo Campos", "1015-5", 1480.30));
        accounts.add(new Account(16, "Camila Nunes", "1016-6", 3960.20));
        accounts.add(new Account(17, "Gustavo Mendes", "1017-7", 6120.00));
        accounts.add(new Account(18, "Renata Cardoso", "1018-8", 2340.55));
        accounts.add(new Account(19, "Daniel Teixeira", "1019-9", 4570.85));
        accounts.add(new Account(20, "Amanda Oliveira", "1020-0", 1830.45));
    }

    @Override
    public List<Account> getAccounts() {
        // TODO: Implementação de Banco
        return accounts;
    }

    @Override
    public List<Account> getAccountsFilter() {
        return accounts
                .stream()
                .filter(acc -> acc.getBalance() > 5000.00)
                .toList();
    }
}
