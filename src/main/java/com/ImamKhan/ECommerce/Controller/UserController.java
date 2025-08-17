package com.ImamKhan.ECommerce.Controller;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ImamKhan.ECommerce.Dtos.UserDto;
import com.ImamKhan.ECommerce.Service.FileService;
import com.ImamKhan.ECommerce.Service.UserService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	UserService service;
//	@GetMapping
//	public String demo()
//	{
//		return "First Url";
//	}
//	
//	@GetMapping("/response")
//	public ResponseEntity<String> demo2()
//	{
//		return new ResponseEntity<String>("ResponseEntity", HttpStatus.ACCEPTED);
//	}
	
	@PostMapping
	public ResponseEntity<UserDto> addUser(@Valid @RequestBody UserDto dto)
	{
		UserDto savedUser = service.createUser(dto);
		return new ResponseEntity<UserDto>(savedUser, HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<UserDto>> getAllUsers()
	{
		List<UserDto> allUsers = service.getAllUsers();
		return new ResponseEntity<List<UserDto>>(allUsers, HttpStatus.FOUND);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<UserDto> findById(@PathVariable String id)
	{
		UserDto u = service.getUserById(id);
		
		return new ResponseEntity<UserDto>(u, HttpStatus.FOUND);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> userDeleteById(@PathVariable String id)
	{
		service.DeleteUser(id);
		return new ResponseEntity<String>(id+" Has been deleted", HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<UserDto> updateById(@PathVariable String id,@RequestBody UserDto dto)
	{
		UserDto updatedUser = service.UpdateUser(id, dto);
		return new ResponseEntity<UserDto>(updatedUser, HttpStatus.OK);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/findByEmail")
	public ResponseEntity<UserDto> getUserByEmail(@RequestParam String email)
	{
		UserDto u = service.getUserByEmail(email);
		return new ResponseEntity<UserDto>(u, HttpStatus.FOUND);
	}
	
//	@GetMapping("/city/{city}")
//	public ResponseEntity<List<UserDto>> getByCity(@PathVariable String city)
//	{
//		List<UserDto> users = service.getUserByCity(city);
//		return new ResponseEntity<List<UserDto>>(users, HttpStatus.FOUND);
//	}
	
	@GetMapping("/keyword/{keyword}")
	public ResponseEntity<List<UserDto>> getByKeyword(@PathVariable String keyword)
	{
		List<UserDto> users = service.getUserByKeyword(keyword);
		return new ResponseEntity<List<UserDto>>(users, HttpStatus.FOUND);
	}
	
	@Value("${user.image}")
	private String imagePath;
	
	@Autowired
	FileService fileService;
	
	@PreAuthorize("hasRole('USER')")
	@PostMapping("/image/{id}")
	public ResponseEntity<String> uploadImageAPI(@RequestParam("userImage")MultipartFile file, @PathVariable String id)
	{
		String uploadImage = this.fileService.uploadImage(file, imagePath);
		
		UserDto user = this.service.getUserById(id);
		user.setImage(uploadImage);
		this.service.UpdateUser(id, user);
		
		return new ResponseEntity<String>(uploadImage, HttpStatus.OK);
	}
	
	@PreAuthorize("hasRole('USER')")
	@GetMapping("/image/{id}")
	public void serveImage(@PathVariable String id, HttpServletResponse httpServletResponse)
	{
		UserDto dto = this.service.getUserById(id);
		String image = dto.getImage();
		
		InputStream inputStream = this.fileService.getImage(imagePath, image);
		
		httpServletResponse.setContentType(MediaType.IMAGE_JPEG_VALUE);
		
		try {
			StreamUtils.copy(inputStream, httpServletResponse.getOutputStream());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
}
