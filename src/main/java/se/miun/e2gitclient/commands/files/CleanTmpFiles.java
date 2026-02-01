package se.miun.e2gitclient.commands.files;

import se.miun.e2gitclient.commands.Command;
import se.miun.e2gitclient.logger.E2GitLogger;
import se.miun.e2gitclient.support.AppConfig;

import java.util.logging.Logger;

/**
 * Command for cleaning temporary files in the E2Git client.
 * This command performs the cleanup of temporary files associated with the current repository. It also
 * encrypts the repository's file name before initiating the cleanup process.
 * @author Leif Rogell
 */
public final class CleanTmpFiles extends BaseCommandFiles implements Command {

    private final Logger LOGGER = E2GitLogger.getLogger(this.getClass());

    /**
     * Executes the command to clean temporary files.
     * This method encrypts the repository name using AES, sets the encrypted file name, and then cleans
     * the temporary files using the {@link FileUtils#cleanTmpFiles()} method. If the operation is successful,
     * it returns a success response. If an error occurs, an error response with the exception message is returned.
     * @return a JSON-like string indicating success or failure of the operation.
     */
    @Override
    public String execute() {

        try {
            aesHandler.setInput(currentRepo.getRepoName() + AppConfig.ZIP_SUFFIX);
            aesHandler.encrypt();
            currentRepo.setEncFileName(utils.base64ToHex(aesHandler.getOutput()));

            fileUtils.cleanTmpFiles();
            return "{" + AppConfig.COMMAND_SUCCESS + "="
                + AppConfig.NONE + ",}";

        } catch (Exception e) {
            return "{" + AppConfig.ERROR_KEY + "="
                + e.getMessage() + ",}";
        }
    }
}
