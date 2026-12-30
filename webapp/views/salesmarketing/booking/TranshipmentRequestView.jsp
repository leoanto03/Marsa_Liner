<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header.jsp"%>
  <!-- <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li><a>Operation</a></li>
    <li><a x-ui-sref="app.operations.loading">Sales  And Marketing</a></li>
    <li><a x-ui-sref="app.operations.loading.loadingsummary" > Transhipment Booking Request </a></li>
    <li><a x-ui-sref="">Transhipment Booking Request View</a></li>
   </ol> -->
  </div>
  <div class="panel-body">
   <section widget-grid id="widget-grid">
    <div class="row">
     <article class="col-sm-12">
      <div class="panel-body">
       <form class="form-horizontal" name="bookingRequestViewForm"
        novalidate>
        <div class="row">
         <div class="col-lg-12">
         
        <div class="col-sm-12 col-md-3 col-lg-3">
           <div class="form-group">
            <label class="col-md-5 control-label">Booking Date</label>
            <div class="col-md-7">
             <label class="col-md-15 control-label text-left">{{transbookingRequest.bookReqDt}}</label>
            </div>
           </div>
          </div>
          <div class="col-sm-12 col-md-3 col-lg-3">

           <div class="form-group">
            <label class="col-md-5 control-label">Vessel</label>
            <div class="col-md-7">
             <label class="col-md-5 control-label">{{transbookingRequest.vesselId}}</label>
            </div>
           </div>
          </div>
          <div class="col-sm-12 col-md-3 col-lg-3">
           <div class="form-group">
            <label class="col-md-5 control-label">Voyage</label>
            <div class="col-md-7">
             <label class="col-md-15 control-label text-left">{{transbookingRequest.voyageNo}}</label>
            </div>
           </div>
          </div>
          <div class="col-sm-12 col-md-3 col-lg-3">

           <div class="form-group">
            <label class="col-md-5 control-label">Sector</label>
            <div class="col-md-7">
             <label class="col-md-15 control-label text-left">{{transbookingRequest.sectorId}}</label>
            </div>
         </div>
</div>
     <div class="row" >
         <div class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12">
          <div class="widget-body no-padding ">
           <div class="table-responsive ">
            <table id="dt_basic"
             class="table table-striped table-bordered table-hover dataTable no-footer">
             <thead class="dataTables-Main-Head">
              <tr>
               <th class="width_7" rowspan="2">MLO</th>
               <th class="width_7" rowspan="2">POL</th>
                 <th class="width_7" rowspan="2">POT1</th>                 
                   <th class="width_7" rowspan="2">POT2</th>
                     <th class="width_7" rowspan="2">POT3</th>
                       <th class="width_7" rowspan="2">POT4</th>
               <th class="width_7" rowspan="2">FPOD</th>
 <!--               <th class="width_7" rowspan="2">SLOT ACCOUNT</th>
               <th class="width_7" rowspan="2">SUB SLOT</th> -->
               <th class="width_1">M20</th>
               <th class="width_1">M40</th>
               <th class="width_1">M45</th>
               <th class="width_1">D20</th>
               <th class="width_1">D40</th>
               <th class="width_1">D45</th>
               <th class="width_1">R20</th>
               <th class="width_1">R40</th>
               <th class="width_1">OOG20</th>
               <th class="width_1">OOG40</th>
               <th class="width_1">RI20</th>
               <th class="width_1">RI40</th>
               <th class="width_7" rowspan="2">MH40</th>
               <th class="width_7" rowspan="2">DH40</th>
               <th class="width_7" rowspan="2">RH40</th>
               <th class="width_7" rowspan="2">DI20</th>
               <th class="width_7" rowspan="2">DI40</th>
               <th class="width_7" rowspan="2">MI20</th>
               <th class="width_7" rowspan="2">MI40</th>
               <th class="width_7" rowspan="2">FLEXI</th>
               <th class="width_7" rowspan="2">IM51</th>
                   <th class="width_7" rowspan="2">TOTAL_TEUS</th>
                       <th class="width_7" rowspan="2">WEIGHT</th>
                           <th class="width_7" rowspan="2">SLOT_LOSS</th>
                              <th class="width_7" rowspan="2">REMARKS</th>
                                 <th class="width_7" rowspan="2">WO</th>
                                    <th class="width_7" rowspan="2">STACK</th>
                                       <th class="width_7" rowspan="2">INVOICE_TO</th>
                                          <th class="width_7" rowspan="2">IMCHARGE</th>
                                             <th class="width_7" rowspan="2">SHIPMENT</th>

              </tr>
             </thead>
           <tbody>
              <tr data-ng-repeat="(trIndex, objLoadingSummary) in TransbookingRequestDetail">
               <td>{{objLoadingSummary.mlo}}</td>
<!--                <td>{{objLoadingSummary.slotShortName}}</td>
               <td>{{objLoadingSummary.subslotShortName}}</td> -->
               <td>{{objLoadingSummary.pol}}</td>
               <td>{{objLoadingSummary.pot1}}</td>
               <td>{{objLoadingSummary.pot2}}</td>
                <td>{{objLoadingSummary.pot3}}</td>
               <td>{{objLoadingSummary.pot4}}</td>
               <td>{{objLoadingSummary.fpod}}</td>
               <td>{{objLoadingSummary.m20}}</td>
               <td>{{objLoadingSummary.m40}}</td>
               <td>{{objLoadingSummary.m45}}</td>
               <td>{{objLoadingSummary.d20}}</td>
               <td>{{objLoadingSummary.d40}}</td>
               <td>{{objLoadingSummary.d45}}</td>
               <td>{{objLoadingSummary.r20}}</td>
               <td>{{objLoadingSummary.r40}}</td>
               <td>{{objLoadingSummary.oog20}}</td>
               <td>{{objLoadingSummary.oog40}}</td>
               <td>{{objLoadingSummary.ri20}}</td>
               <td>{{objLoadingSummary.ri40}}</td>
               <td>{{objLoadingSummary.mh40}}</td>
               <td>{{objLoadingSummary.dh40}}</td>
               <td>{{objLoadingSummary.rh40}}</td>
               <td>{{objLoadingSummary.di20}}</td>
               <td>{{objLoadingSummary.di40}}</td>
               <td>{{objLoadingSummary.mi20}}</td>
               <td>{{objLoadingSummary.mi40}}</td>
                <td>{{objLoadingSummary.totTues}}</td>
               <td>{{objLoadingSummary.flexi}}</td>
               <td>{{objLoadingSummary.im51}}</td>
               <td>{{objLoadingSummary.weight}}</td>
                <td>{{objLoadingSummary.oogsl}}</td>
                 <td>{{objLoadingSummary.remarks}}</td>
                  <td>{{objLoadingSummary.wo}}</td>
                    <td>{{objLoadingSummary.stackCode}}</td>  
                  <td>{{objLoadingSummary.invoiceToShort}}</td>
                  <td>{{objLoadingSummary.imCharge}}</td>
                     <td>{{objLoadingSummary.shipment}}</td>
     
              </tr>
             </tbody> 
            </table>
                 <div class="form-actions">
         <div class="row">
          <div class="col-md-12">
           <button class="btn btn-danger" data-ng-click="cancelView()"
            type="button">
            <i class="fa fa-close"></i> Cancel
           </button>
          </div>
         </div>
        </div>
           </div>
          </div>
         </div>
        </div>
         </div>
        </div>
       </form>
      </div>
     </article>
    </div>
   </section>
  </div>
 </div>
</div>