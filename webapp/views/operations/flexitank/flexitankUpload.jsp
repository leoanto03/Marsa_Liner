<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.font-size-10 {
	font-size: 13px;
	width: 68px;
}

#new {
	font-size: 20px !important;
	margin: 1px 0px 0px 0px;
	color: rgba(23, 38, 129, 0.83);
}

/* #help_cls { */
/* 	position: absolute; */
/* 	margin-left: 9px; */
/* 	height:100% !important; */
/* 	width:3%; */
/* 	left:23%; */
/* } */
.panel-title {
	font-weight: bold;
	font-size: 14px !important;
}

/* div.popover fade bottom in{ */
/*     left: 277.516px !important; */

/*     width: 94% !important; */
/*     } */
.popover.bottom {
	width: 100% !important;
	max-width: 400px !important;
	margin-left: -2px !important;
}

.popover-title {
	text-align: center;
	font-weight: bold;
}
</style>
<div class="wrapper-md">
	<form class="form-horizontal " name="reportHeaderForm">
		<div class="panel panel-default panel-default-form"
			data-st-table="displayedCollection" data-st-safe-src="rowCollection">
			<%@include file="/views/layout/panel-header-form.jsp"%>
			<div class="panel-body jarvis-content "
				data-st-table="slotMessageItems" data-st-safe-src="slotMessageList">

				<div class="widget-body ">
					<input type="hidden" value="${form_code}" id="form_code_id">

					<div class="form-horizontal">
						<%@include file="/views/layout/dgHeader.jsp"%>

					</div>


					<%-- <security:authorize access="hasRole('${form_code}_${upload}')"> --%>
						
					<%-- </security:authorize> --%>

				
				</div>
				<div align="center"><button class="btn btn-danger" type="button" 
							style="background-color: blueviolet; border-color: blueviolet;"
							ng-click="fileUpload()">Upload</button>
							
							<button class="btn btn-info" type="button" 
							ng-click="search(reportHeader,'R')">Requested</button>
								<button class="btn btn-success" type="button" 
							ng-click="search(reportHeader,'A')">Approved</button>
							<button class="btn btn-danger" type="button" 
							ng-click="search(reportHeader,'C')">Rejected</button>
							</div>
			</div>

		</div>
			<!-- <header id="btntoggle" data-role="heading"
				class="btn btn-default col-sm-12 col-md-12 col-lg-12"
				data-ng-click="isCollapsed = !isCollapsed">
				<div class="row">
					<a>Report Header</a>
				</div>
			</header> -->
			<!-- <div data-role="content" class="form-horizontal panel"
				data-collapse="isCollapsed">
				<ul class="dragList row list-unstyled">
					<li data-ng-repeat="column in messageHeaderList"
						data-ng-drop="true"
						data-ng-drop-success="onDropComplete($index, $data,$event)"
						class="col-sm-3 col-md-3 col-lg-3">
						<div class="row" data-ng-drag="true" data-ng-drag-data="column">
							<label class="control-label col-md-8">{{column.title}} :</label>
							<div class="col-md-4">
								<label class="i-checks m-b-none checkbox"> <input
									type="checkbox" data-ng-click="getSelectedColumn(column)"
									data-ng-model="column.visible"
									data-ng-disabled="column.isDefault" /><i></i>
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
				<a id="slotExport" stype="display:none"
					href="filePath/SlotMessage.xlsx" download="SlotMessage.xlsx"></a>
				<div class="form-actions">
    <div class="row">
    <div class=" col-md-12">
    <button class="btn btn-default btn-success" data-ng-click="filterColumn()">Filter</button>
    </div>
    </div>
    </div>

			</div> -->
					<!-- <table class="table table-striped b-t b-light table-hover dataTable no-footer">
         <thead class="dataTables-Main-Head">
         <tr>
         <th  class="sorting"  data-st-sort="column.id"  data-ng-repeat ="column in columnHeader" 
          data-ng-class={hide:(!column.visible)}><span ng-if="column.columnType == null ">{{column.title}}</span>
          <label class="i-checks m-b-none" ng-if="column.columnType != null">
	         <input type="checkbox" id="slotMsgChkAll" ng-model="slotMsgChkAll" ng-change="checkSlotMsgAll(slotMsgChkAll)">
	        <i></i>
	        </label>
          </th>
         </tr>
         </thead>
    	<tr data-ng-repeat="item in slotMessageItems" data-item="item"  data-columns="columnHeader">
    	</tr>
  	</table> -->
				

			<div class="table-responsive " ng-if="contDtlList.length > 0">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
								<tr>
								         <td class="width_1 text-center"></td>
									<th class="sorting width_8">Voyage</th>
									<th class="sorting width_8">Container No</th>
									<th class="sorting width_8">Booking Refernce No</th>
									<th class="sorting width_8">Commodity</th>
									<th class="sorting width_8">POL</th>
									<th class="sorting width_8">POD</th>
									<th class="sorting width_8">No Of Units</th>
										<th class="sorting width_8">Net Weight</th>
										<th class="sorting width_5">Status</th>
									</tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(trIndex,objDistanceItem)  in contDtlList">
						<td class="width_1 text-center"><label class="i-checks m-b-none">
             <!--  <input type="checkbox" ng-model="objItem.checkalt"> -->
            <input type="checkbox"  ng-model="objDistanceItem.select" id="select{{trIndex}}" ng-change="checkApproved(objDistanceItem)"> 
              <i></i>
             </label></td> 
	        <td>{{objDistanceItem.vessel}}</td>
									<td>{{objDistanceItem.containerNo}}</td>
									<td>{{objDistanceItem.bookingRefNo}}</td>
									<td>{{objDistanceItem.commodity}}</td>
									<td>{{objDistanceItem.pol}}</td>
									<td>{{objDistanceItem.pod}}</td>
									<td>{{objDistanceItem.noOfUnits}}</td>
										<td>{{objDistanceItem.netWeight}}</td>
										<td>{{objDistanceItem.status}}</td>
										
								</tr>
							<!-- </thead>
							<tbody>
								<tr ng-repeat="slot in displayedCollection"
									ng-if="displayedCollection.length>0">
									<td class="width_1"><label class="i-checks m-b-none">
											<input type="checkbox" ng-model="slot.select"
											ng-change="checkSlotMsg(slot.select)"> <i></i>
									</label></td>
									<td nowrap ng-repeat="column in columnHeader"
										data-ng-class={hide:(!column.visible)}><span
										ng-if="column.columnType == null ">{{slot[column.id]}}</span>
										 <label class="i-checks m-b-none" ng-if="column.columnType != null">
	         <input type="checkbox" ng-model="slot.select" ng-change="checkSlotMsg(slot.select)">
	        <i></i>
	        </label></td>
	        
								</tr>
							</tbody> -->
						</table>
							<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
						</div>
						<div>	</div>
						<div align="center" ng-if="contDtlList.length > 0" style="margin-top: 1%;">
							<button class="btn btn-success" type="button" 
							ng-click="approve(contDtlList)">Approve</button>
								<button class="btn btn-danger" type="button" 
							ng-click="reject(contDtlList)">Reject</button>
                        </div>
					
					
	</form>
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
   <a href="assets/docs/Flexi_Tank_Sample.xlsx" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadSlotMessage()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>



<script type="text/javascript">
 $(document).ready(function(){
     $('[data-toggle="popover"]').popover();   
 });
 </script>
