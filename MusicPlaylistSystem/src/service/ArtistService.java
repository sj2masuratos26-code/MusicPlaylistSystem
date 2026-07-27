/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.util.ArrayList;
import model.Artist;
import repository.ArtistRepository;

public class ArtistService {

    private ArtistRepository repository = new ArtistRepository();

    public void addArtist(int id,String name){

        repository.addArtist(new Artist(id,name));

    }

    public ArrayList<Artist> getArtists(){

        return repository.getArtists();

    }

    public void updateArtist(int id,String name){

        Artist artist = repository.findArtist(id);

        if(artist!=null){

            artist.setArtistName(name);

        }

    }

    public void deleteArtist(int id){

        repository.deleteArtist(id);

    }

}
