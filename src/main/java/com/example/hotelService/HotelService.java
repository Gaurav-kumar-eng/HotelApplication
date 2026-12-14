
package com.example.hotelService;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Model.Hotel;
import com.example.dto.HotelRequest;
import com.example.repository.HotelRepository;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    public Hotel getHotelById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Hotel not found with id: " + id));
    }

    public Hotel createHotel(HotelRequest hotelRequest) {
        Hotel hotel = new Hotel();

        hotel.setCity(hotelRequest.getCity());
        hotel.setName(hotelRequest.getName());
        hotel.setRating(hotelRequest.getRating());

        return hotelRepository.save(hotel);
    }

    public void deleteHotelById(Long id) {
        hotelRepository.deleteById(id);
    }
}
