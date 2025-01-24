package cm.connect.technology.lotostudio.customers.web.api;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Paths;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cm.connect.technology.lotostudio.customers.entities.User;
import cm.connect.technology.lotostudio.customers.enums.AppEnum;
import cm.connect.technology.lotostudio.customers.enums.SecurityConstants;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;
import cm.connect.technology.lotostudio.customers.service.impl.UserService;

import net.coobird.thumbnailator.Thumbnails;

@RestController
@RequestMapping(value = "api/images")
public class ImageRestController {
	private Logger logger = LoggerFactory.getLogger(ImageRestController.class);
	@Autowired
	private UserService userService;


	/**
	 * getImgProfilByUsernameTaille
	 * @param username
	 * @param width
	 * @param height
	 * @param token
	 * @return byte[]
	 * @throws IOException
	 * @throws NoSuchFileException
	 * @throws FormValidationException
	 */
	@GetMapping(path = "/profil/id/{idUser}/{width}/{height}" , produces = MediaType.IMAGE_PNG_VALUE)
	public byte[] getImgProfilByIdTaille(
			@PathVariable("idUser") Long idUser,
			@PathVariable("width") int width,
			@PathVariable("height") int height
	) throws IOException, NoSuchFileException, FormValidationException {
		User user = userService.findId(idUser);
		logger.info(idUser.toString());
		return Files.readAllBytes(Paths.get(System.getProperty("user.home")+ AppEnum.PATH_LOCATION_IMAGES_PROFIL + checkImg(user.getCustomer().getImage(), width, height, AppEnum.PATH_LOCATION_IMAGES_PROFIL)));
	}
	
	/**
	 * check profile image by filename
	 * @param filename
	 * @param width
	 * @param height
	 * @return byte[]
	 * @throws IOException
	 * @throws NoSuchFileException
	 * @throws FormValidationException
	 */
	@GetMapping(path = "/profil/filename/{filename}/{width}/{height}" , produces = MediaType.IMAGE_PNG_VALUE)
	public byte[] getImgProfilByFilenameTaille(
			@PathVariable("filename") String filename,
			@PathVariable("width") int width,
			@PathVariable("height") int height
	) throws IOException, NoSuchFileException, FormValidationException {
		return Files.readAllBytes(Paths.get(System.getProperty("user.home")+ AppEnum.PATH_LOCATION_IMAGES_PROFIL + checkImg(filename, width, height, AppEnum.PATH_LOCATION_IMAGES_PROFIL)));
	}
	
	private String getFileName(String filename, int width, int height) {
		String[] files = filename.split("\\.");
		return files[0] + "-" + width + "-" + height + "." + files[1];
	}
	
	private String checkImg(String filename, int width, int height, String path) throws IOException {
		String fileConpress = getFileName(filename, width, height);
		if(!Files.exists(Paths.get(System.getProperty("user.home")+ path + fileConpress))) {
			Thumbnails.of(new File(System.getProperty("user.home")+ path + filename))
            .size(width, height)
            .outputQuality(SecurityConstants.IMG_QUALITY)
            .toFile(System.getProperty("user.home")+ path + fileConpress);
		}
		return fileConpress;
	}

}
