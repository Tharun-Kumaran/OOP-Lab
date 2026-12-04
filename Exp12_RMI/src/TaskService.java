// THARUN KUMARAN
// 2117250020478

import java.rmi.*;

public interface TaskService extends Remote {
    String executeTask(String clientId, int duration) throws RemoteException;
}
