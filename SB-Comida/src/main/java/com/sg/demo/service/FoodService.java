package com.sg.demo.service;
import com.sg.demo.model.Food;
import com.sg.demo.repository.FoodRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FoodService {

    private final FoodRepository foodRepository;

    public FoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }


    // Método para obter todas as comidas
    public List<Food> getAllFoods() {
        return foodRepository.findAll();
    }

    //Criar nova comida
    public Food createFood(Food food) {
        return foodRepository.save(food);
    }


    // Deletar comida
    public void deleteFood(Long id) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found with id " + id));
        foodRepository.deleteById(id);
    }

}
