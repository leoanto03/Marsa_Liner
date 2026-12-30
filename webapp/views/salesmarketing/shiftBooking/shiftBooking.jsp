<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
     <div class="panel-heading panel-heading-form font-bold">
              <ol class="breadcrumb inline-block padding-left-10">
                 <li>
                  <a x-ui-sref="app.finance">Sales & Marketing</a>
                 </li>
                 <li>
                  <a x-ui-sref="app.finance.invoice">Shift Booking</a>
                 </li>
                </ol>
               </div>
				<div class="panel-body">
					<form name="sailingsReportForm" class="form-horizontal">
					
  
      <div class="row">

     <!-- Shift From  -->
     
     <input type="hidden" value="${form_code}" id="form_code_id">
   <div class="col-sm-12 col-md-5 ol-lg-4">
   		<fieldset>
         		
   		<div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">From Vessel</label>
        <div class="col-md-6">
         <selectivity  list="vesselList" property="shiftBookingSearchData.vesselCode" id="vessel_code"></selectivity>
        </div>
       </div>
   		
        <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">From Voyage</label>
        <div class="col-md-6">
         <div id="voyage_select" class="selectivity-input example-input selectivity-slot voyage_sel">
         <selectivity  list="voyageList" property="shiftBookingSearchData.voyageId" id="voyage_id"></selectivity>
			</div>
        </div>
       </div>
       
        <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">From POL</label>
        <div class="col-md-6">
         <div id="voyage_select" class="selectivity-input example-input selectivity-slot voyage_sel">
         <selectivity  list="polList" property="shiftBookingSearchData.pol" id="POL"></selectivity>
			</div>
        </div>
       </div>
       
        <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">From POD</label>
        <div class="col-md-6">
         <div id="voyage_select" class="selectivity-input example-input selectivity-slot voyage_sel">
         <selectivity  list="podList" property="shiftBookingSearchData.pod" id="POD"></selectivity>
			</div>
        </div>
       </div>
		    
	     <div class="form-group form-group-label-left">
	     	<label class="col-md-4 col-md-offset-1 control-label ">From FPOD</label>
	     	<div class="col-md-6">
	      		<div id="voyage_select" class="selectivity-input example-input selectivity-slot voyage_sel">
	      			<selectivity  list="fpodList" property="shiftBookingSearchData.fpod" id="FPOD"></selectivity>
				</div>
	    	</div>
	    </div> 
       
        <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">Ex-Voyage</label>
        <div class="col-md-6">
         <div id="voyage_select" class="selectivity-input example-input selectivity-slot voyage_sel">
         <selectivity  list="exvoyageList" property="shiftBookingSearchData.exvoyage" id="exvoyage"></selectivity>
			</div>
        </div>
       </div>
       
      <!--  <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">From Slot A/C</label>
        <div class="col-md-6">
         <div id="slot_select" class="selectivity-input example-input selectivity-slot slot_sel">
      	 <selectivity  list="slotList" property="shiftBookingSearchData.slot" id="mlo_short_name"></selectivity>
			</div>
        </div>
       </div> -->
       
      
       
<!--        <div class="form-group form-group-label-left">
         
        <label class="col-md-4 col-md-offset-1 control-label ">Customer</label>
         <div class="col-md-6">
         <selectivity  list="customerList" property="shiftBookingSearchData.customer" id="mlo_short_name"></selectivity>
         </div>
       </div> -->
       
      </fieldset>
      </div>
   
  
  <!-- Shift To  -->
  
   <div class="col-sm-12 col-md-5 ol-lg-4">
   		<fieldset>
   		
   		<div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">To Vessel</label>
        <div class="col-md-6">
         <selectivity  list="vesselList" property="shiftBookingSearchData.vesselCodeTo" id="vessel_codeTo"></selectivity>
        </div>
       </div>
   		
        <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">To Voyage</label>
        <div class="col-md-6">
         <div id="voyage_select" class="selectivity-input example-input selectivity-slot voyage_sel">
         <selectivity  list="voyageListTo" property="shiftBookingSearchData.voyageIdTo" id="voyage_idTo"></selectivity>
			</div>
        </div>
       </div>
       
        <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">To POL</label>
        <div class="col-md-6">
         <div id="voyage_select" class="selectivity-input example-input selectivity-slot voyage_sel">
         <selectivity  list="polListTo" property="shiftBookingSearchData.polTo" id="POLTo"></selectivity>
			</div>
        </div>
       </div>
       
        <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">To POD</label>
        <div class="col-md-6">
         <div id="voyage_select" class="selectivity-input example-input selectivity-slot voyage_sel">
         <selectivity  list="podListTo" property="shiftBookingSearchData.podTo" id="PODTo"></selectivity>
			</div>
        </div>
       </div>
	   
        <div class="form-group form-group-label-left">
        	<label class="col-md-4 col-md-offset-1 control-label ">To FPOD</label>
        	<div class="col-md-6">
         		<div id="voyage_select" class="selectivity-input example-input selectivity-slot voyage_sel">
         			<selectivity  list="fpodList" property="shiftBookingSearchData.fpodTo" id="FPODTo"></selectivity>
   				</div>
        	</div>
       </div> 
       
       <!-- <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">To Slot A/C</label>
        <div class="col-md-6">
         <div id="slot_select" class="selectivity-input example-input selectivity-slot slot_sel">
      	 <selectivity  list="slotListTo" property="shiftBookingSearchData.slotTo" id="mlo_short_nameTo"></selectivity>
			</div>
        </div>
       </div> -->
       
      
       
<!--        <div class="form-group form-group-label-left">
         
        <label class="col-md-4 col-md-offset-1 control-label ">Customer</label>
         <div class="col-md-6">
         <selectivity  list="customerList" property="shiftBookingSearchData.customer" id="mlo_short_name"></selectivity>
         </div>
       </div> -->
       
      </fieldset>
      </div>
      
            
  
   </div>
      <div class="form-actions">
	<div class="row">
		<div class="col-md-12">
  <div class="col-md-1">
        
        <span class ="padding-left-10">
     <a class="btn btn-success btn-sm" data-ng-click="helpVideo('Shift_Booking','Shift Booking Help')">Help video</a>           
      </span>
      </div>
       <div class="col-md-11">
		<button class="btn btn-success"
				type="submit" ng-click="getSearchList(shiftBookingSearchData)">View
						</button>
				<button class="btn btn-info" type="button"
						ng-click="reset()">
					<i class="fa fa-undo"></i> Reset
					</button>
				</div>
					</div>
				</div>
    </div>
				
  <br/>
 <!--  </div> -->
  
  <!-- End Header -->
  
  <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]" ng-click="multiSelect(displayedCollection)">
         <i></i>
        </label>
       </th>
         <th class="sorting" st-sort="bookingRequestNo"> REQ. ID</th>
       <th class="sorting" st-sort="bookingDetailId">REQ. DTL ID</th>
       <th class="sorting" st-sort="pol">POL</th>
       <th class="sorting" st-sort="pod">POD</th>
       <th class="sorting" st-sort="fpod">FPOD</th>
       <th class="sorting" st-sort="exvoyage">EX-VOYAGE</th>
       <th class="sorting" st-sort="mloname">CUST</th>
        <th class="sorting" st-sort="stackName">STACK</th>
        <th class="sorting" st-sort="slotName">SLOT</th>
         <th class="sorting" st-sort="weight">WEIGHT</th>
          <th class="sorting" st-sort="teus">TEUS</th>
          <th class="sorting" st-sort="remarks">REMARKS</th>  
      </tr>
      <tr>
      <th>
      </th>
      <th>
         <input st-search="bookingRequestNo" placeholder="REQ. ID" class="input-sm form-control" type="search" />
        </th>
         <th>
         <input st-search="bookingDetailId" placeholder="REQ. DTL ID" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="pol" placeholder="POL" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="pod" placeholder="POD" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="fpod" placeholder="FPOD" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="exvoyage" placeholder="EX-VOYAGE" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="mloname" placeholder="CUST" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="stackName" placeholder="STACK" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="slotName" placeholder="SLOT" class="input-sm form-control" type="search" />
        </th> 
          <th>
         <input st-search="weight" placeholder="WEIGHT" class="input-sm form-control" type="search" />
        </th> 
          <th>
         <input st-search="teus" placeholder="TUES" class="input-sm form-control" type="search" />
        </th> 
        <th></th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
      <td>
	  <label class="i-checks m-b-none"> <input type="checkbox" ng-model="objItem.select" id="select{{trIndex}}" ><i></i></label>
	  </td>
	  <td>
	  <span class="tool-tip-span" ng-bind="objItem.bookingRequestNo"></span>
	  </td>
	  <td>
	  <span class="tool-tip-span" ng-bind="objItem.bookingDetailId"></span>
	  </td>
	  <td>
	  <span class="tool-tip-span text-nowrap" ng-bind="objItem.pol"></span>
	  </td>
	  <td>
	  <span class="tool-tip-span text-nowrap" ng-bind="objItem.pod"></span>
	  </td>	  
     <td>
     <span class="tool-tip-span" ng-bind="objItem.fpod"></span>
     </td>  
      <td>
     <span class="tool-tip-span" ng-bind="objItem.exvoyage"></span>
     </td>	  
	  <td>
	  <span class="tool-tip-span" ng-bind="objItem.mloname"></span>
	  </td>
	  <td>
	  <span class="tool-tip-span" ng-bind="objItem.stackName"></span>
	  </td>
	  <td>
	  <span class="tool-tip-span" ng-bind="objItem.slotName"></span>
	  </td>
	  <td>
	  <span class="tool-tip-span" ng-bind="objItem.weight"></span>
	  </td>
	  <td>
	  <span class="tool-tip-span" ng-bind="objItem.teus"></span>
	  </td>	
	  <td>
	  <!-- <input type="text" class="form-control input-sm input-remarks" name="remarks{{trIndex}}" id="remarks{{trIndex}}"  ng-model="objItem.remarks"/> -->
	  <textarea id="remarks{{trIndex}}" name="remarks{{trIndex}}" rows="4" cols="40"  ng-model="objItem.remarks"></textarea>
	  </td>	       
                      
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="12" class="text-center">No Records Found</td>
      </tr>
       <tr x-ng-show="!showEmptyLabel">
      <td colspan="12" align="center"> <button class="btn btn-success"
				type="submit" ng-click="dotShiftBooking(shiftBookingSearchData,displayedCollection)">SUBMIT
						</button>
						</td>
	</tr>					
      
     </tbody>
    </table>
   </div>
<%--    <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer> --%>
   <div class="modal fade" id="proformaModal" tabindex="-1" role="dialog" aria-labelledby="proformaModalLabel">
  <div class="modal-dialog modal-lg" role="document">
    <div class="modal-content">

      <div class="modal-header">
        <h4 class="modal-title">Existing Proforma Request/Invoice Found</h4>
      </div>

      <div class="modal-body">
        <p>The following proforma request/invoice already exist. Do you want to continue and shift the proforma request/invoice as well?</p>
        <table class="table table-bordered table-striped">
          <thead>
            <tr>
              <th>Booking Detail ID</th>
              <th>Proforma Invoice No</th>
              <th>CB Receipt No</th>
            </tr>
          </thead>
          <tbody>
            <tr ng-repeat="item in proformaDetailList">
              <td>{{ item.bookingDetailID }}</td>
              <td>{{ item.proformaInvoiceNo }}</td>
              <td>{{ item.cbReceiptNo }}</td>
            </tr>
          </tbody>
        </table>
      </div>

      <div class="modal-footer">
        <button type="button" class="btn btn-success" ng-click="proceedWithShift()">Yes, Proceed</button>
        <button type="button" class="btn btn-danger" data-dismiss="modal">No, Cancel</button>
      </div>

    </div>
  </div>
</div>
  </div>
 </div>
 </form>
 </div>
 </div>
 </div>
 </div>
 
</div>
 
<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
  <a href="assets/docs/Booking_Request_Sample.xls" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadBookingRequest()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
</script>
