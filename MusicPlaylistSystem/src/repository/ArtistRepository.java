/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package repository;

import java.util.ArrayList;
import model.Artist;

public class ArtistRepository {

    private ArrayList<Artist> artists = new ArrayList<>();

    public void addArtist(Artist artist){
        artists.add(artist);
    }

    public ArrayList<Artist> getArtists(){
        return artists;
    }

    public Artist findArtist(int id){

        for(Artist artist : artists){

            if(artist.getArtistId()==id){
                return artist;
            }

        }

        return null;
    }

    public void deleteArtist(int id){

        Artist artist = findArtist(id);

        if(artist!=null){
            artists.remove(artist);
        }

    }

}
