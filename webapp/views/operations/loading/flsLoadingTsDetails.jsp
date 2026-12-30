<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="lBookingSummary">
<%-- 		<%@include file="/views/layout/panel-header.jsp"%> --%>
		<div class="pull-right"
			style="position: absolute; top: 54px; right: 42%;">
			<div class="row" style="line-height: 30px; height: 30px;">
				<div class="col-md-12 ">
					<div class="col-md-4">
						<%-- 			  <security:authorize access="hasRole('${form_code}_${delete_all}')"> --%>
						<!--     					<button class="btn btn-success hide deletebtn" type="button" tooltip="Delete" style=" background-color: #34a853; border-color: #34a853;" -->
						<!-- 				ng-click="deleteAllBooking(displayedCollection,$index)"> -->
						<!-- 				<i class="fa">Delete All</i> -->
						<!-- 			</button>	 -->
						<%-- 			</security:authorize> --%>
					</div>
					<div class="col-md-8 ">

						<%-- 						  <security:authorize access="hasRole('${form_code}_${delete_all}')"> --%>
						<!--     					<button class="btn btn-success hide deletebtn" type="button" tooltip="Delete" style=" background-color: #34a853; border-color: #34a853;" -->
						<!-- 				ng-click="deleteveresk(displayedCollection,$index)"> -->
						<!-- 				<i class="fa">Delete Veresk Entries</i> -->
						<!-- 			</button>	 -->
						<%-- 			</security:authorize> --%>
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
							<th class="sorting" st-sort="voyageNo">Voyage</th>
							<th class="sorting" st-sort="exVoyage">Ex. Voyage</th>
							<th class="sorting" st-sort="pol">POL</th>
							<th class="sorting" st-sort="pod">Pod</th>
							<th class="sorting" st-sort="fpod">Fpod</th>
							<th class="sorting" st-sort="slotShortName">Cust</th>
<!-- 							<th class="sorting" st-sort="pod">Sailing Date</th> -->
<!-- 							<th class="sorting" st-sort="mloname">Slot Sub Slot</th> -->
<!-- 							<th class="sorting" st-sort="stackCode">STACK</th> -->
							<th class="sorting" st-sort="m20">M20</th>
							<th class="sorting" st-sort="m40">M40</th>
							<th class="sorting" st-sort="m45">M45</th>
							<th class="sorting" st-sort="d20">D20</th>
							<th class="sorting" st-sort="d40">D40</th>
							<th class="sorting" st-sort="d45">D45</th>
							<th class="sorting" st-sort="r20">R20</th>
							<th class="sorting" st-sort="r40">R40</th>
							<th class="sorting" st-sort="oog20">OOG20</th>
							<th class="sorting" st-sort="oog40">OOG40</th>
							<th class="sorting" st-sort="ri20">RI20</th>
							<th class="sorting" st-sort="ri40">RI40</th>
							<th class="sorting" st-sort="total20">Total 20</th>
							<th class="sorting" st-sort="total40">Total 40</th>
							<th class="sorting" st-sort="totalTeus">Total Teus</th>
							<th class="sorting" st-sort="mh40">MH 40</th>
							<th class="sorting" st-sort="dh40">DH 40</th>
							<th class="sorting" st-sort="rh40">RH 40</th>
							<th class="sorting" st-sort="di20">DI 20</th>
							<th class="sorting" st-sort="di40">DI 40</th>
							<th class="sorting" st-sort="mi20">MI 20</th>
							<th class="sorting" st-sort="mi40">MI 40</th>
							<th class="sorting" st-sort="flexi20">FL 20</th>
							<th class="sorting" st-sort="flexi40">FL 40</th>
							<th class="sorting" st-sort="oogsl">OOG SL</th>
							<th class="sorting" st-sort="weight">Weight</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objItem in displayedCollection">
							<td>{{objItem.voyageNo}}</td>
							<td>{{objItem.exvoyage}}</td>
							<td>{{objItem.pol}}</td>
							<td>{{objItem.pod}}</td>
							<td>{{objItem.fpod}}</td>
							<td>{{objItem.mloShortName}}</td>
							<td>{{objItem.m20}}</td>
							<td>{{objItem.m40}}</td>
							<td>{{objItem.m45}}</td>
							<td>{{objItem.d20}}</td>
							<td>{{objItem.d40}}</td>
							<td>{{objItem.d45}}</td>
							<td>{{objItem.r20}}</td>
							<td>{{objItem.r40}}</td>
							<td>{{objItem.oog20}}</td>
							<td>{{objItem.oog40}}</td>
							<td>{{objItem.ri20}}</td>
							<td>{{objItem.ri40}}</td>
							<td>{{objItem.ri20}}</td>
							<td>{{objItem.total20}}</td>
							<td>{{objItem.total40}}</td>
							<td>{{objItem.totalTeus}}</td>
							<td>{{objItem.mh40}}</td>
							<td>{{objItem.dh40}}</td>
							<td>{{objItem.rh40}}</td>
							<td>{{objItem.di20}}</td>
							<td>{{objItem.di40}}</td>
							<td>{{objItem.mi20}}</td>
							<td>{{objItem.mi40}}</td>
							<td>{{objItem.flexi20}}</td>
							<td>{{objItem.flexi40}}</td>
							<td>{{objItem.oogsl}}</td>
							<td>{{objItem.weight}}</td>
							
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
<style>
.deletebtn {
	display: block !important;
}
</style>