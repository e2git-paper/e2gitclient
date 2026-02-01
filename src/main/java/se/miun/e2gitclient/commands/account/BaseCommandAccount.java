package se.miun.e2gitclient.commands.account;

import se.miun.e2gitclient.crypto.EncryptionHandler;
import se.miun.e2gitclient.crypto.EncryptionFactory;
import se.miun.e2gitclient.commands.login.BaseCommandLogin;
import se.miun.e2gitclient.logger.E2GitLogger;
import se.miun.e2gitclient.support.AppConfig;

import java.util.logging.Logger;

/**
 * Abstract base class for account-related commands.
 * Extends {@link BaseCommandLogin} and provides shared logic and encryption handler
 * setup for commands dealing with user accounts.
 * @author Leif Rogell
 */
public abstract class BaseCommandAccount extends BaseCommandLogin {

    private final Logger LOGGER = E2GitLogger.getLogger(this.getClass());
    protected EncryptionHandler aesHandler = EncryptionFactory.getEncryptionHandler(AppConfig.CRYPTO_AES);

}
