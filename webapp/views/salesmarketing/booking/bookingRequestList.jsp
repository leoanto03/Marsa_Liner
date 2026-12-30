<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="pull-right" style="position: absolute;top: 54px;right: 42%;">
	<div class="row" style="line-height: 30px;height: 30px;">
		<div class="col-md-12 ">
		<div class="col-md-4">
			  <security:authorize access="hasRole('${form_code}_${delete_all}')">
    					<button class="btn btn-success hide deletebtn" type="button" tooltip="Delete" style=" background-color: #34a853; border-color: #34a853;"
				ng-click="deleteAllBooking(displayedCollection,$index)">
				<i class="fa">Delete All</i>
			</button>	
			</security:authorize>
			</div>
					<div class="col-md-8 ">

						  <security:authorize access="hasRole('${form_code}_${delete_all}')">
    					<button class="btn btn-success hide deletebtn" type="button" tooltip="Delete" style=" background-color: #34a853; border-color: #34a853;"
				ng-click="deleteveresk(displayedCollection,$index)">
				<i class="fa">Delete Veresk Entries</i>
			</button>	
			</security:authorize>
			</div>
		</div>
	</div>
</div>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]" >
         <i></i>
        </label>
       </th>
         <th class="sorting" st-sort="bookingRequestNo"> REQ. ID</th>
       <th class="sorting" st-sort="bookingDetailId">REQ. DTL ID</th>
        <th class="sorting" st-sort="bookReqDt">BOOKING DATE</th>
       <th class="sorting" st-sort="vesselId">VESSEL</th>
       <th class="sorting" st-sort="voyageNo">VOYAGE</th>
       <th class="sorting" st-sort="pol">POL</th>
       <th class="sorting" st-sort="pod">POD</th>
       <th class="sorting" st-sort="mloname">CUST</th>
          <th class="sorting" st-sort="stackCode">STACK</th>
       <th class="text-center">ACTION</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]" data-ng-model="objItem.isSelect">
         <i></i>
        </label>
       </td>
        
       <td><span ng-if="objItem.urIsView=='t'">
       <a  class="text-u-l" data-ng-click="viewBookingRequest(objItem.bookingRequestNo)">{{objItem.bookingRequestNo}}</a>
       </span>
         <span ng-if="objItem.urIsView=='f'">
        <a  class="text-u-l">{{objItem.bookingRequestNo}}</a>
         </span>
       </td> 
 <!--         <td ><a  class="text-u-l" data-ng-click="viewBookingRequest(objItem.bookingRequestNo)">{{objItem.bookingRequestNo}}</a></td>  -->
        <td> {{objItem.bookingDetailId}} </td>
        <td> {{objItem.bookReqDt}} </td>
        <td>{{objItem.vesselId}}</td>
       <td>{{objItem.voyageNo}}</td>
       <td>{{objItem.pol}}</td>
       <td>{{objItem.pod}}</td>
       <td>{{objItem.mloname}}</td>     
       <td>{{objItem.stackCode}}</td>           
       <td class="td-actions text-center">
       
           <security:authorize access="hasRole('${form_code}_${modify}')">
        <span ng-if="objItem.urIsEdit=='t'">
         <i class="fa  fa-pencil text-success text" data-ng-click="editbookingRequest(objItem.bookingRequestNo)"></i>
        </span>
         </security:authorize> 
       <security:authorize access="hasRole('${form_code}_${delete}')">
       <span ng-if="objItem.urIsDelete=='t'">
      <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objItem.bookingRequestNo,objItem.bookingDetailId,$index)"></i>
        </span>
            </security:authorize> 
       </td> 
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6" class="text-center">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
 </div>
</div>
 <div  class="LoadingIndicator" style="display:none;">
  <div id="loading-bar-spinner">
  <div class="cg-busy-default-sign">
  <div class="cg-busy-default-spinner">
  <div class="bar1"></div>
  <div class="bar2"></div>
  <div class="bar3"></div>
  <div class="bar4"></div>
  <div class="bar5"></div>
  <div class="bar6"></div>
  <div class="bar7"></div>
  <div class="bar8"></div>
  <div class="bar9"></div>
  <div class="bar10"></div>
  <div class="bar11"></div>
  <div class="bar12"></div>
  </div><div class="cg-busy-default-text ng-binding">Loading...</div></div></div>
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
  <a href="assets/docs/Booking_Request.xls" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadBookingRequest('U')">Upload</button>
   <button class="btn btn-info" type="button" ng-click="uploadBookingRequest('O')">Overwrite</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
 <script type="text/ng-template" id="uploadAlertModal">
<div class="row"> 
 <div class="col-lg-12">
<br><br>
<div><span class="padding-left-30" style="color: green;">File Uploaded Successfully!</span></div><br>
 <div><span class="padding-left-30" style="color: red;">{{errorData}}</span></div>
</div>
</div>
<div class="modal-footer">
    <button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</script>
<script type="text/ng-template" id="uploadFailAlertModal">
<div class="row"> 
 <div class="col-lg-12">
<br><br>
<div><span class="padding-left-30" style="color: red;"> Failed! {{uploadFailAlertModalMsg}}</span></div><br>
</div>
</div>
<div class="modal-footer">
    <button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</script>
<style>
.deletebtn{
display:block !important;
}
</style>