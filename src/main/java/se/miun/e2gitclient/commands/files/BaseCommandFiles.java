package se.miun.e2gitclient.commands.files;

import se.miun.e2gitclient.crypto.EncryptionHandler;
import se.miun.e2gitclient.crypto.EncryptionFactory;
import se.miun.e2gitclient.commands.BaseCommand;
import se.miun.e2gitclient.logger.E2GitLogger;
import se.miun.e2gitclient.support.FileUtils;
import se.miun.e2gitclient.support.AppConfig;

import java.util.logging.Logger;

/**
 * Abstract base class for file-related commands in the E2Git client.
 * Provides shared utilities for file operations and AES encryption used across file commands.
 * @author Leif Rogell
 */
public abstract class BaseCommandFiles extends BaseCommand {

    private final Logger LOGGER = E2GitLogger.getLogger(this.getClass());
    protected FileUtils fileUtils = FileUtils.getInstance();
    protected EncryptionHandler aesHandler = EncryptionFactory.getEncryptionHandler(AppConfig.CRYPTO_AES);

}
