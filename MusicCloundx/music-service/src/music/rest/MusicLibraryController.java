package music.rest;

import music.service.IMusicLibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
@RequestMapping("/music")
public class MusicLibraryController {
    @Autowired
    private IMusicLibraryService musicLibraryService;
}
