package com.management.MonaLibrary.message.producers;

import com.management.MonaLibrary.message.MyProducer;
import com.management.MonaLibrary.message.messagedto.BookModelTransportDTO;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BookAddProducerImpl extends MyProducer<BookModelTransportDTO> {

    private static final String bindingname="bookadd-out-0";

    public boolean  send(List<BookModelTransportDTO> books){

        books.forEach( bookModelTransportDTO -> {
            super.send(bindingname,bookModelTransportDTO);
            System.out.println("Book with ISBN: "+bookModelTransportDTO.getISBN()+" has been added to the stock");
        });
        return true;

    }
}
