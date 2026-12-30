<style>
.subcolor1 {
 background: #42a5f5 !important;
 color: #fff !important;
}

.ngdialog .ngdialog-content {
 width: 1124px !important;
}

.custom-color-1 .table-striped>tbody>tr>td, .custom-color-1 .table-striped>tfoot>tr>th
 {
 border: 1px solid #000;
 border-bottom: 1px solid #000;
 color: #1a1a1a;
}

.custom-color-1 .table-striped>thead>tr>th {
 border: 1px solid #000;
 color: #fff;
 border-bottom: 1px solid #000;
 border-left: 1px solid #000;
 border-top: black;
}

.table>tbody>tr>td, .table>tfoot>tr>td {
 padding: 4px 10px;
 font-size: 11px;
}

.table>thead>tr>th {
 padding: 0px 10px 0px 10px;
 font-size: 11px;
}

.subcolor {
 background-color: #ffffff;
 color: #000000;
 font-family: Arial, Helvetica, sans-serif;
 font-size: 8pt;
 font-style: normal;
 text-decoration: none;
}
</style>
<div id="FinalLoadingSummarySubmit">
 <div class="wrapper-md">
  <div class="panel panel-default panel-default-form">
   <div class="panel-heading panel-heading-form font-bold">
    <ol class="breadcrumb inline-block padding-left-10">
     <li><a>Operation</a></li>
     <li><a x-ui-sref="app.operations.loading">Vessel Report</a></li>
     <li><a x-ui-sref="app.operations.loading.loadingsummary">Terminal Departure Report</a></li>

     <li><a x-ui-sref="">View</a></li>
    </ol>
   </div>
   <div class="panel-body">

    <section widget-grid id="widget-grid">
     <div class="row">
      <article class="col-sm-12">

       <div class="panel-body" id="flsSubmit">
        <form class="form-horizontal" name="finalloadingSummaryViewForm"
         novalidate>
         <div class="row">
          <div class="col-sm-12 col-lg-12 col-md-12">
           <div class="col-lg-4 col-sm-4 col-md-4">


            <div class="form-group">
             <label class="col-md-5 control-label bold">Vessel</label>
             <div class="col-md-7">
              <label class="control-label" ng-bind="tdrHeader.vesselName"></label>
             </div>
            </div>
            <!-- <div class="form-group">
             <label class="col-md-5 control-label">Activity</label>
             <div class="col-md-7">
              <label class="control-label" ng-bind="finalloadingSummaryView.activity"></label>
             </div>
            </div> -->
			<div class="form-group">
             <label class="col-md-5 control-label bold">Port</label>
             <div class="col-md-7">
              <label class="control-label" ng-bind="tdrHeader.portCode"></label>
             </div>
            </div>
			<div class="form-group">
             <label class="col-md-5 control-label bold">Vessel Berthed Time</label>
             <div class="col-md-7">
              <label class="control-label" ng-bind="tdrHeader.vesselBerthedTime"></label>
             </div>
            </div>
            <div class="form-group">
             <label class="col-md-5 control-label bold">Commenced Operation</label>
             <div class="col-md-7">
              <label class="control-label" ng-bind="tdrHeader.commencedOpr"></label>
             </div>
            </div>
            
            <div class="form-group">
             <label class="col-md-5 control-label bold">Sailing Draft FWD</label>
             <div class="col-md-7">
              <label class="control-label" ng-bind="tdrHeader.sailingDraftFwd"></label>
             </div>
            </div>
           </div>
           <div class="col-lg-4 col-sm-4 col-md-4">
	           <div class="form-group">
	             <label class="col-md-5 control-label bold">Voyage</label>
	             <div class="col-md-7">
	              <label class="control-label text-left">{{tdrHeader.voyageNo}}</label>
	             </div>
	            </div>
	            <!-- <div class="form-group">
	             <label class="col-md-5 control-label">Vessel Operator</label>
	             <div class="col-md-7">
	              <label class="control-label">{{finalloadingSummaryView.vesseloperator}}</label>
	             </div>
	            </div> -->
				<div class="form-group">
	             <label class="col-md-5 control-label bold">Date</label>
	             <div class="col-md-7">
	              <label class="control-label" ng-bind="tdrHeader.date"></label>
	             </div>
	            </div>
	            <div class="form-group">
	             <label class="col-md-5 control-label bold">Sld Port</label>
	             <div class="col-md-7">
	              <label class="control-label" ng-bind="tdrHeader.sldPort"></label>
	             </div>
	            </div>
				
	            <div class="form-group">
	             <label class="col-md-5 control-label bold">Next Port</label>
	             <div class="col-md-7">
	              <label class="control-label" ng-bind="tdrHeader.nextPort"></label>
	             </div>
	            </div>
	            <div class="form-group">
	             <label class="col-md-5 control-label bold">Sailing Draft AFT</label>
	             <div class="col-md-7">
	              <label class="control-label" ng-bind="tdrHeader.sailingDraftAft"></label>
	             </div>
	            </div>
           </div>
           <div class="col-lg-4 col-sm-4 col-md-4">

	             <div class="form-group">
	             <label class="col-md-5 control-label bold">Service</label>
	             <div class="col-md-7">
	              <label class="control-label text-left">{{tdrHeader.sectorName}}</label>
	             </div>
	            </div>
	            
				<div class="form-group">
	             <label class="col-md-5 control-label bold">VesselArrivalTime</label>
	             <div class="col-md-7">
	              <label class="control-label" ng-bind="tdrHeader.vesselArrivalTime"></label>
	             </div>
	            </div>
				<div class="form-group">
	             <label class="col-md-5 control-label bold">Completed Operation</label>
	             <div class="col-md-7">
	              <label class="control-label" ng-bind="tdrHeader.completedOpr"></label>
	             </div>
	            </div>
	            <div class="form-group">
	             <label class="col-md-5 control-label bold">ETA Next Port</label>
	             <div class="col-md-7">
	              <label class="control-label" ng-bind="tdrHeader.etaNextPort"></label>
	             </div>
	            </div>
           </div>
			
          </div>
         </div>
         <div data-ng-if="flsmessageHeaderList.length > 0">
          <div>
           <header id="btntoggle" data-role="heading"
            class="btn btn-default col-sm-12 col-md-12 col-lg-12"
            data-ng-click="isCollapsed = !isCollapsed">
            <div class="row">
             <a>Report Header</a>
            </div>
           </header>
           <div data-role="content" class="form-horizontal"
            data-collapse="isCollapsed">
            <ul class="dragList row list-unstyled">
             <li data-ng-repeat="column in flsmessageHeaderList"
              class="col-sm-3 col-md-3 col-lg-3">
              <div class="row" data-ng-drag="column.isDraggable"
               data-ng-drop="column.isDraggable"
               data-ng-drop-success="onDropComplete($index, $data,$event)"
               data-ng-drag-data="column" style="width: 100%">
               <label class="control-label col-md-8">{{column.title}}
                :</label>
               <div class="col-md-4">
                <label class="i-checks m-b-none checkbox"> <input
                 type="checkbox"
                 data-ng-click="getSelectedColumn(column)"
                 data-ng-model="column.visible"
                 data-ng-disabled="column.isDefault" /> <i></i>
                </label>
               </div>
              </div>
             </li>
             <li class="col-md-3 col-sm-3 col-lg-3 last-child"
              data-ng-drop="true"
              data-ng-drop-success="onDropComplete($index, $data,$event)">
              <div class="row">
               <div class="col-md-4">
                <label class="i-checks m-b-none checkbox"> </label>
               </div>
              </div>
             </li>
            </ul>
           </div>
          </div>
         </div>

         <div class="row">
          <div class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12">
           <div class="widget-body no-padding ">

            <div class="table-responsive ">
             <div id="LoadingSummaryDetails">
              <table border=1 cellspacing=0 cellpadding=0
               bordercolor="#808080"
               class="table table-striped table-bordered table-hover dataTable no-footer">
               <thead class="dataTables-Main-Head">
                <tr>
                 <th class="width_7 text-center bold" style="text-align:center;"
                  data-ng-repeat="column in flsmessageHeaderList "
                  data-ng-class={hide:(!column.visible)}
                  rowspan={{column.rowspan}} colspan={{column.colspan}}>{{column.title}}</th>
                </tr>

               </thead>
               <tbody id="viewLoadingSummary">
               </tbody>
              </table>
              
              
             </div>
            </div>
            
            <!-- raghavan -->
	             
	             
               
	             	
            
           </div> <!-- /widget-body -->
          </div>
         
         </div>
         <br>
        <div class="row">
         <div class="col-lg-12 col-sm-12 col-md-12">
           <div class="table-responsive ">
           <table border=1 cellspacing=0 cellpadding=0
               bordercolor="#808080"
               class="table table-striped table-bordered table-hover dataTable no-footer">
               <thead class="dataTables-Main-Head">
                <tr>
                 <th class="width_7 text-center bold" style="text-align:center;">Bunker Type</th>
                 <th class="width_7 text-center bold" style="text-align:center;">Arrival (MT)</th>
                 <th class="width_7 text-center bold" style="text-align:center;">Departure (MT))</th>
                 <th class="width_7 text-center bold" style="text-align:center;">Received (MT)</th>
                </tr>

               </thead>
               <tbody >
                 <tr  ng-repeat="obj in bunkerQtyList">
                  <td class="width_7 text-center bold" ng-bind="obj.bunkerName"></td>
                  <td class="width_7 text-right" ng-bind="obj.arrivalQty"></td>
                  <td class="width_7 text-right"  ng-bind="obj.departureQty"></td>
                  <td class="width_7 text-right" ng-bind="obj.receivedQty"></td>
                 </tr>
               </tbody>
              </table>
             </div>
             </div>
             <div class="col-lg-12 col-sm-12 col-md-12 padding-top-10">
             <div class="col-lg-4 col-sm-4 col-md-4">
                <div class="form-group">
                <label class="col-md-4 control-label">Remarks</label>
                <div class="col-md-6">
                  <textarea class="form-control" rows="2" cols="8" id="txtRemarks" ng-model="tdrHeader.remarks" ></textarea>
                </div>
               </div>
               </div>
               <div class="col-lg-4 col-sm-4 col-md-4">
                <div class="form-group">
                <label class="col-md-4 control-label">Arrival Remarks</label>
                <div class="col-md-6">
                 <textarea class="form-control" rows="2" cols="8" id="txtArrivalRemarks" ng-model="tdrHeader.arrivalRemarks" ></textarea>
                </div>
               </div>
               </div>
               <div class="col-lg-4 col-sm-4 col-md-4">
                <div class="form-group">
                <label class="col-md-5 control-label">Departure Remarks</label>
                <div class="col-md-6">
                <textarea class="form-control" rows="2" cols="8" id="txtDepartureRemarks" ng-model="tdrHeader.departureRemarks" ></textarea>
                </div>
               </div>
               </div>
               </div>
        </div> <!-- /row -->
         <div class="widget-body no-padding margin-top-2"
          id="LoadingSummaryDetailsforSlot">

          <table style="width: 100%" align=center>
           <tr>
            <td>
             <table bgcolor=white>
              <tr>
               <td>
                <table cellspacing="0" cellpadding="0"
                 bordercolor="#808080" border="1" bgcolor="#ffffff">

                 <tr class="subcolor1">
                  <td class="text-center" rowspan=2><span
                   class="bold padding-spac">POL</span></td>
                  <td class="text-center" rowspan=2><span
                   class="bold padding-spac">POD</span></td>
                  <td class="text-center" style='text-align: center;' colspan=5
                   data-ng-repeat="objSlotvalue in slotList"><span
                   class="bold padding-spac" >{{objSlotvalue.slotName}}</span></td>
                  <td colspan=5 class="text-center" style='text-align: center;'><span
                   class="bold padding-spac">Total</span></td>
                 </tr>
                 <tr class="subcolor1">
                  <td
                   class="text-center padding-both-side-2 padding-top-bottom-2"
                   data-ng-repeat-start="objSlotvalue in slotList"><span
                   class="bold padding-spac">{{objSlotvalue.column20 }}</span></td>
                  <td
                   class="text-center padding-both-side-2 padding-top-bottom-2"><span
                   class="bold padding-spac">{{objSlotvalue.column40}}</span></td>


                  <td
                   class="text-center padding-both-side-2 padding-top-bottom-2"><span
                   class="bold padding-spac">{{objSlotvalue.columntotal}}</span></td>
                  <td
                   class="text-center padding-both-side-2 padding-top-bottom-2"><span
                   class="bold padding-spac">{{objSlotvalue.columnWeight}}</span></td>
                  <td
                   class="text-center padding-both-side-2 padding-top-bottom-2"
                   data-ng-repeat-end><span class="bold padding-spac">{{objSlotvalue.columnSlotLoss}}</span></td>
                  <td class="text-center padding-both-side-2"><span
                   class="bold padding-spac">20'S</span></td>
                  <td class="text-center padding-both-side-2"><span
                   class="bold padding-spac">40'S</span></td>
                  <td class="text-center padding-both-side-2"><span
                   class="bold padding-spac">Total Teus</span></td>
                  <td class="text-center padding-both-side-2"><span
                   class="bold padding-spac">Weight</span></td>
                  <td class="text-center padding-both-side-2"><span
                   class="bold padding-spac">Slot Loss</span></td>

                 </tr>

                 <tr class="subcolor" data-ng-repeat="objValues in  rows">
                  <td class='text-center padding-spac'>{{objValues.pol}}</td>
                  <td class='text-center padding-spac'>{{objValues.pod}}</td>
                  <td
                   data-ng-repeat-start="slotListvalues in objValues.slotList track by $index"
                   class='text-right padding-spac' style='text-align: right;'>
                   {{slotListvalues.total20}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{slotListvalues.tota40}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{slotListvalues.totaltues}}</td>
                  <td class="text-right padding-spac" style='text-align: right;'>{{slotListvalues.totalweight}}</td>
                  <td data-ng-repeat-end class="text-right padding-spac"
                   style='text-align: right;'>{{slotListvalues.totalSlotLoss}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{objValues.finaltotal20}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{objValues.finaltotal40}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{objValues.finaltotaltues}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{objValues.finaltotalweight}}</td>
                  <td class="text-right padding-spac" style='text-align: right;'>{{objValues.finaltotalSlotLoss}}</td>
                 </tr>
                 <tr class="table_custom1Colors subcolor" style='color: green;'>
                  <td colspan=2>Sub Total For {{subTotalRow.pol}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'
                   data-ng-repeat-start="slotfinalListvalues in subTotalRow.subTotalRowValues[0] ">{{slotfinalListvalues.total20}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{slotfinalListvalues.tota40}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{slotfinalListvalues.totaltues}}</td>
                  <td class="text-right padding-spac" style='text-align: right;'>{{slotfinalListvalues.totalweight}}</td>
                  <td data-ng-repeat-end class="text-right padding-spac"
                   style='text-align: right;'>{{slotfinalListvalues.totalSlotLoss}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{subTotalRow.finalt20}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{subTotalRow.finalt40}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{subTotalRow.finaltot}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{subTotalRow.finalweight}}</td>
                  <td class="text-right padding-spac" style='text-align: right;'>{{subTotalRow.finalSlotloss}}</td>

                 </tr>

                 <tr class="table_customGrandTotalColor subcolor padding-spac"
                  style='color: blue;'>
                  <td colspan=2>Grand Total</td>
                  <td
                   data-ng-repeat-start="slotfinalListvalues in subTotalRow.subTotalRowValues[0] "
                   class='text-right padding-spac' style='text-align: right;'>{{slotfinalListvalues.total20}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{slotfinalListvalues.tota40}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{slotfinalListvalues.totaltues}}</td>
                  <td class="text-right padding-spac" style='text-align: right;'>{{slotfinalListvalues.totalweight}}</td>
                  <td data-ng-repeat-end class="text-right padding-spac"
                   style='text-align: right;'>{{slotfinalListvalues.totalSlotLoss}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{subTotalRow.finalt20}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{subTotalRow.finalt40}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{subTotalRow.finaltot}}</td>
                  <td class='text-right padding-spac' style='text-align: right;'>{{subTotalRow.finalweight}}</td>
                  <td class="text-right padding-spac" style='text-align: right;'>{{subTotalRow.finalSlotloss}}</td>
                 </tr>
                </table>

               </td>
              </tr>
             </table>
            </td>
           </tr>
           <tr>
            <td>&nbsp;</td>
           </tr>
          </table>



         </div>

         
         <div class="row"  data-ng-if="globalLoadingSummaryDetails.length > 0">
    <div class="col-md-12">
      <div class="col-md-6"> 
      <div class="form-group">
        <label class="col-md-4 control-label">File Name</label>
        <div class="col-md-5">
        <input type="text" ng-model="finalloadingSummaryView.fileName" class="form-control input-sm " >
       </div>
       </div>
    </div>
    <div class="col-md-6">
      <div class="form-group">
        <label class="col-md-4 control-label">Email Id</label>
        <div class="col-md-5">
        <input type="text" ng-model="finalloadingSummaryView.email" class="form-control input-sm "   >
       </div>
        <button class="btn btn-success"  data-ng-click="sendEmail(finalloadingSummaryView,rows,subTotalRow.subTotalRowValues[0],samePol);">
         <i class="fa fa-envelope"></i>
         Send Email 
        </button>
       </div>
       </div>
    </div>
   </div>
     
      


         <div class="form-actions">
          <div class="row">
           <!-- <button class="btn btn-success" class="printsa"
            data-ng-click="printfloadingsummary()" type="button">
            <i class="fa fa-print"></i> Print
           </button>
 -->
           <button id="exportXl" class="btn btn-primary"
            data-ng-click="Exportfloadingsummary(finalloadingSummaryView,rows,subTotalRow.subTotalRowValues[0],samePol)"
            type="button">
            <i class="fa fa-print"></i> Export
           </button>

           <button class="btn btn-danger" data-ng-click="cancelfls()"
            type="button">
            <i class="fa fa-close"></i> Cancel
           </button>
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
</div>
