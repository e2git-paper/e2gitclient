package se.miun.e2gitclient.commands.account;

import se.miun.e2gitclient.commands.Command;
import se.miun.e2gitclient.logger.E2GitLogger;
import se.miun.e2gitclient.support.AppConfig;
import se.miun.e2gitclient.support.Utils;

import java.util.Map;
import java.util.HashMap;
import java.util.logging.Logger;

/**
 * Command class responsible for fetching the list of users associated with the account.
 * Validates server connectivity and access credentials before making the request.
 * @author Leif Rogell
 */
public final class RequestUserList extends BaseCommandAccount implements Command {

    private final Logger LOGGER = E2GitLogger.getLogger(this.getClass());
    private Utils utils = Utils.getInstance();

    /**
     * Executes the request to retrieve the user list from the server.
     * Validates connection and access token before making the request.
     * @return JSON string representing the user list or an error message.
     */
    @Override
    public String execute() {
        if (conn.getServerConnectivity() && credentials.hasAccessToken()) {
            return requestUserList();
        } else {
            Map<String, String> responseMap = new HashMap<>();
            responseMap.put(AppConfig.ERROR_KEY, AppConfig.ERROR_CONNECTION);
            return utils.mapToString(responseMap);
        }
    }

    /**
     * Prepares and sends a request to the server to retrieve the user list.
     * @return JSON string containing the user list or server response.
     */
    private String requestUserList() {
        Map<String, String> postData = new HashMap<>();
        postData.put(AppConfig.COMMAND_KEY, AppConfig.COMMAND_REQUEST_USER_LIST);
        postData.put(AppConfig.CREDENTIAL_ACCOUNT_NR, credentials.getAccountNumber());
        postData.put(AppConfig.CREDENTIAL_USERNAME, credentials.getUsername());
        postData.put(AppConfig.CREDENTIAL_ACCESS_TOKEN, credentials.getAccessToken());

        return conn.sendPostRequest(postData);
    }
}
