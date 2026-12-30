<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.ngdialog-content{
width: 76% !important;
  bottom: 160px !important;
  margin: 0 auto !important;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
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
       <th class="text-center">ACTION</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       
       <td><!-- <span ng-if="objItem.urIsView=='true'">
       <a  class="text-u-l" data-ng-click="viewBookingRequest(objItem.bookingRequestNo)">{{objItem.bookingRequestNo}}</a>
       </span> -->
         <span >
        {{objItem.bookingRequestNo}}
         </span>
       </td>
        <!--  <td ><a  class="text-u-l" data-ng-click="viewBookingRequest(objItem.bookingRequestNo)">{{objItem.bookingRequestNo}}</a></td> -->
        <td> {{objItem.bookingDetailId}} </td>
        <td> {{objItem.bookReqDt}} </td>
        <td>{{objItem.vesselId}}</td>
       <td>{{objItem.voyageNo}}</td>
       <td>{{objItem.pol}}</td>
       <td>{{objItem.pod}}</td>
       <td>{{objItem.mloname}}</td>           
       <td class="td-actions text-center" >
           <security:authorize access="hasRole('${form_code}_${modify}')">
         <i class="fa  fa-pencil text-success text"  data-ng-click="editbookingRequest(objItem.bookingRequestNo)"></i>
         </security:authorize>
       <security:authorize access="hasRole('${form_code}_${delete}')">
      <i class="fa fa-trash-o text-danger-dker text"  data-ng-click="deleteRow(objItem.bookingRequestNo,objItem.bookingDetailId,$index)"></i>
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
 <div class="row">
		<div class="col-sm-12 col-md-12 col-lg-12">
			<span class ="padding-left-10">
		 		<a class="btn btn-success btn-sm" data-ng-click="helpVideo()"> Provisional Booking Request Help </a>	         	
		    </span>		    
	    </div>
	</div> 
</div>
 <script type="text/ng-template" id="provBookingRequestHelpModal">
<div class="modal-header"> Provisional Booking Request Help </div>
<div class="row">
<div class="width_97 m-n-auto">
	<iframe title='YouTube video player' class='booking-request-video-player' type='text/html'
        width='1024' height='500' src='feederhelpvideos/Provisional_Booking_Request.mp4'
        type='application/x-shockwave-flash' allowscriptaccess='always' allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script> 

