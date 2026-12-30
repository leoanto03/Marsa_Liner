<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <section widget-grid id="widget-grid">
    <div class="row">
     <div class="col-lg-12">
<!--       <div class="col-sm-12 col-md-3 col-lg-3">
       <div class="form-group">
        <label class="col-md-5 control-label">Booking Date</label>
        <div class="col-md-7">
         <label class="col-md-15 control-label text-left">{{bookingRequest.bookReqDt}}</label>
        </div>
       </div> 
      </div> -->
      <div class="col-sm-12 col-md-3 col-lg-3">
       <div class="form-group">
        <label class="col-md-5 control-label">Vessel</label>
        <div class="col-md-7">
         <label class="col-md-5 control-label">{{bookingRequest.vesselId}}</label>
        </div>
       </div>
      </div>
      <div class="col-sm-12 col-md-3 col-lg-3">
       <div class="form-group">
        <label class="col-md-5 control-label">Voyage</label>
        <div class="col-md-7">
         <label class="col-md-15 control-label text-left">{{bookingRequest.voyageNo}}</label>
        </div>
       </div>
      </div>
      <div class="col-sm-12 col-md-3 col-lg-3">
       <div class="form-group">
        <label class="col-md-5 control-label">Sector</label>
        <div class="col-md-7">
         <label class="col-md-15 control-label text-left">{{bookingRequest.sectorId}}</label>
        </div>
       </div>
      </div>
      <div class="row">
       <div class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12">
        <div class="widget-body no-padding ">
         <div style="overflow-x: scroll; overflow-y: hidden;">
          <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer">
           <thead class="dataTables-Main-Head">
            <tr>
             <th class="width_7" rowspan="2">MLO</th>
               <th class="width_7" rowspan="2">STACK</th>
             <th class="width_7" rowspan="2">POL</th>
             <th class="width_7" rowspan="2">POD</th>
                            <th class="width_7" rowspan="2">FPOD</th>
             <th class="width_7" rowspan="2">SLOT</th>
             <th class="width_7" rowspan="2">SUB SLOT</th>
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
             <th class="width_7" rowspan="2">DI45</th>
             <th class="width_7" rowspan="2">MI20</th>
             <th class="width_7" rowspan="2">MI40</th>
            
             <th class="width_7" rowspan="2">ODO20</th>
             <th class="width_7" rowspan="2">ODO40</th>
             
             <th class="width_7" rowspan="2">OOGI20</th>
             <th class="width_7" rowspan="2">OOGI40</th>
             
             <th class="width_7" rowspan="2">FLEXI_20</th>
             <th class="width_7" rowspan="2">FLEXI_40</th>
             <th class="width_7" rowspan="2">IM51_20</th>
             <th class="width_7" rowspan="2">IM51_40</th> 
             <th class="width_7" rowspan="2">TOTAL_TEUS</th>
             <th class="width_7" rowspan="2">WEIGHT</th>
             <th class="width_7" rowspan="2">SLOT_LOSS</th>
             <th class="width_7" rowspan="2">REMARKS</th>
             <th class="width_7" rowspan="2">WO</th>
             <th class="width_7" rowspan="2">INVOICE_TO</th>
             <th class="width_7" rowspan="2">IMCHARGE</th>
             <th class="width_7" rowspan="2">SHIPMENT</th>
             <th class="width_7" rowspan="2">SPECUAL</th>
            </tr>
           </thead>
           <tbody>
            <tr data-ng-repeat="(trIndex, objLoadingSummary) in bookingRequestDetail">
             <td>{{objLoadingSummary.mlo}}</td>
               <td>{{objLoadingSummary.stackCode}}</td>
               <td>{{objLoadingSummary.pol}}</td>
               <td>{{objLoadingSummary.pod}}</td>
               <td>{{objLoadingSummary.fpod}}</td>
             <td>{{objLoadingSummary.slotShortName}}</td>
             <td>{{objLoadingSummary.subslotShortName}}</td>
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
             
             <td>{{objLoadingSummary.di45}}</td>
             
             <td>{{objLoadingSummary.mi20}}</td>
             <td>{{objLoadingSummary.mi40}}</td>
             
             <td>{{objLoadingSummary.odo20}}</td>
             <td>{{objLoadingSummary.odo40}}</td>
             <td>{{objLoadingSummary.oogi20}}</td>
             <td>{{objLoadingSummary.oogi40}}</td>             
             
             <td>{{objLoadingSummary.flexi20}}</td>
             <td>{{objLoadingSummary.flexi40}}</td>
             <td>{{objLoadingSummary.im51_20}}</td>
             <td>{{objLoadingSummary.im51_40}}</td>    
             <td>{{objLoadingSummary.totTues}}</td>
             <td>{{objLoadingSummary.weight}}</td>
             <td>{{objLoadingSummary.oogsl}}</td>
             <td>{{objLoadingSummary.remarks}}</td>
             <td>{{objLoadingSummary.wo}}</td>
             <td>{{objLoadingSummary.invoiceToShort}}</td>
             <td>{{objLoadingSummary.imCharge}}</td>
             <td>{{objLoadingSummary.shipment}}</td>
                  <td>{{objLoadingSummary.special}}</td>
            </tr>
           </tbody>
           
           
           <tfoot ng-if="actionFlag === 'H'" style="background-color: #f2f2f2; font-weight: bold;">
            <tr>
                <!-- colspan 36 covers all columns before TOTAL_TEUS -->
                <td colspan="35" class="text-center"> Totals :</td>
                <td class="text-center">{{viewTotals.teu}}</td>
                <td class="text-center">{{viewTotals.weight | number:3}}</td>
                <td colspan="8"></td> 
            </tr>
        </tfoot>
           
           
          </table>
         </div>
         <div class="form-actions">
          <div class="row">
           <div class="col-md-12">
            <button class="btn btn-danger" ng-if="actionFlag !=== 'H'" data-ng-click="cancelView()" type="button">
             <i class="fa fa-close"></i>
             Cancel
            </button>
           </div>
          </div>
         </div>
        </div>
       </div>
      </div>
     </div>
    </div>
   </section>
  </div>
 </div>
</div>