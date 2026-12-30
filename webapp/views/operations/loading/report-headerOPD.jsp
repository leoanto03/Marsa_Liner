
    <div class="row book-widget-row">
    <div class="col-sm-12 col-md-12 col-lg-12">
     <div class="col-sm-4 col-md-4 col-lg-4">


      <fieldset>
      
       <div class="form-group">
        <label class="col-md-4 control-label">
         Vessel
        </label>
        <div class="col-md-8">
        <selectivity list="vesselList" property="reportHeader.vesselname" id="vessel"></selectivity>
        </div>
       </div>


      <div class="form-group">
        <label class="col-md-4 control-label">
         Customer
        </label>
        <div class="col-md-8">
        <selectivity list="customerList" property="reportHeader.customer" id="customer"></selectivity>
       </div>
       </div>
       
       
        <div class="form-group">
        <label class="col-md-4 control-label">
         Booking No
        </label>
        <div class="col-md-8">
        <input type="text" data-ng-model="reportHeader.bookrequesetid"  name="bookingNo" id="bookingNo" class="form-control input-sm ng-pristine ng-valid ng-touched" capitalize></input>
        </div>
       </div>

      </fieldset>
     </div>



     <div class="col-sm-4 col-md-4 col-lg-4">
      <fieldset>
      
      <div class="form-group">
        <label class="col-md-4 control-label">
         Voyage
        </label>
        <div class="col-md-8">
        <selectivity list="voyageList" property="reportHeader.voyage" id="voyage"></selectivity>
        </div>
       </div>


       <div class="form-group">
        <label class="col-md-4 control-label">
         Loading No
        </label>
        <div class="col-md-8">
        <input type="text" data-ng-model="reportHeader.loadingNo"  name="loadingNo" id="loadingNo" class="form-control input-sm ng-pristine ng-valid ng-touched" capitalize></input>
        </div>
       </div>

       <div class="form-group">
        <label class="col-md-4 control-label">
        Bill No
        </label>
        <div class="col-md-8">
        <input type="text" data-ng-model="reportHeader.billno"  name="billNo" id="billNo" class="form-control input-sm ng-pristine ng-valid ng-touched" capitalize></input>
        </div>
       </div>
 </fieldset>
     </div>


     <div class="col-sm-4 col-md-4 col-lg-4">
      <fieldset>
        <div class="form-group">
        <label class="col-md-4 control-label">
         POL
        </label>
        <div class="col-md-8">
        <div class="col-md-4 nopadding">
        <selectivity list="polList" property="reportHeader.pol" id="pol"></selectivity>
         </div>
         <div class="col-md-8 nopadding">
         <label class="col-md-4 control-label">
          POD
        </label>
        <div class="col-md-6 col-sm-push-2 nopadding">
        <selectivity list="podList" property="reportHeader.pod" id="pod"></selectivity>
         </div>
         </div>
        </div>
       </div>


       <div class="form-group">
        <label class="col-md-4 control-label">
         Invoice No
        </label>
        <div class="col-md-8">
        <input type="text" data-ng-model="reportHeader.invoiceno"  name="invoiceNo" id="invoiceNo" class="form-control input-sm ng-pristine ng-valid ng-touched" capitalize></input>
        </div>
       </div>
       
         <div class="form-group">
        <label class="col-md-4 control-label">
         Quotation No
        </label>
        <div class="col-md-8">
        <input type="text" data-ng-model="reportHeader.quotationNo"  name="quotationNo" id="quotationNo" class="form-control input-sm ng-pristine ng-valid ng-touched" capitalize></input>
        </div>
       </div>

    </fieldset>
     </div>
    </div>
    </div>
    