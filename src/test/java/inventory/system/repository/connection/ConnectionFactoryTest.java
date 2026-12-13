package inventory.system.repository.connection;

import inventory.system.util.connection.ConnectionFactory;
import org.junit.jupiter.api.Test;

import java.sql.Connection;

class ConnectionFactoryTest
{
    @Test
    void getConnection()
    {
        Connection connection = ConnectionFactory.getConnection();
    }
}