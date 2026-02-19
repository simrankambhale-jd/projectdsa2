package dsaproject;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class VisualizerController {

    private final DSAService dsaService;

    public VisualizerController(DSAService dsaService) {
        this.dsaService = dsaService;
    }

    // HOME PAGE
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("stack", dsaService.getStack());
        model.addAttribute("queue", dsaService.getQueue());
        model.addAttribute("stackSize", dsaService.getStack().size());
        model.addAttribute("queueSize", dsaService.getQueue().size());

        return "index";
    }

    // STACK PUSH
    @PostMapping("/stack/push")
    public String pushStack(@RequestParam int value) {
        dsaService.pushStack(value);
        return "redirect:/";
    }

    // STACK POP
    @PostMapping("/stack/pop")
    public String popStack() {
        dsaService.popStack();
        return "redirect:/";
    }

    // QUEUE ENQUEUE
    @PostMapping("/queue/enqueue")
    public String enqueue(@RequestParam int value) {
        dsaService.enqueue(value);
        return "redirect:/";
    }

    // QUEUE DEQUEUE
    @PostMapping("/queue/dequeue")
    public String dequeue() {
        dsaService.dequeue();
        return "redirect:/";
    }
}

