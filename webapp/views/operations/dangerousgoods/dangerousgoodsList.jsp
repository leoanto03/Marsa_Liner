<style>
.tableFixed {
	overflow-y: scroll;
	table-layout: fixed;
	width: auto;
	max-height: 612px;
}

.HeaderFreeze>thead {
	position: sticky;
	z-index: 20;
	top: 0px;
	left: 0px;
}

.HeaderFreeze .first-col {
	position: sticky;
	left: -9px;
	z-index: 1;
}

.HeaderFreeze  .second-col {
	position: sticky;
	left: 100px;
	z-index: 1;
}
</style>


<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>

		<div class="panel panel-default">

			<div class="form-body form-horizontal">
				<div class="row m-t-sm">


					<div class="col-sm-12 col-md-4 col-lg-4 ">
						<fieldset>


							<div class="form-group">
								<label class="col-md-5 control-label">Status </label>
								<div class="col-md-6 inputGroupContainer">
									<selectivity list="statusList" property="dgtktBean.status"
										name="status" ng-model="dgtktBean.status"></selectivity>
								</div>
							</div>


						</fieldset>
					</div>




					<div class="col-sm-12 col-md-4 col-lg-4 ">
						<fieldset>


							<div class="form-group">
								<label class="col-md-5 control-label">Valid From </label>
								<div class="col-md-6 inputGroupContainer">
									<ng-bs3-datepicker data-ng-model="dgtktBean.fromDate"
										id="fromDate" name="fromDate" date-format="DD/MM/YYYY" />
								</div>
							</div>


						</fieldset>
					</div>


					<div class="col-sm-12 col-md-4 col-lg-4 ">

						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Valid To </label>
								<div class="col-md-6 inputGroupContainer">

									<ng-bs3-datepicker data-ng-model="dgtktBean.toDate" id="toDate"
										name="toDate" date-format="DD/MM/YYYY" />
								</div>
							</div>


						</fieldset>
					</div>
				</div>


				<div class="row m-t-sm">
					<div align="center">

						<div class="col-md-12 ">

							<button class="btn btn-success" type="button"
								data-ng-click="search();">
								<i class="fa fa-search"></i> Search
							</button>


							<button id="exportXl" class="btn btn-primary"
								data-ng-click="exportExcel()" type="button">
								<i class="fa fa-print"></i> Export Excel
							</button>
							<a id="excelExportDG" style="display: none"
								ng-href={{dgtktBean.filePath}} download={{dgtktBean.fileName}}></a>


							<button ng-if="dgtktBean.userId == 'M001'" class="btn btn-info"
								style="background-color: #cd010c;" type="button"
								ng-click="SyncMailGenTkt()">
								<i class="fa-solid fa-skull"></i>Generate Ticket
							</button>

							<button class="btn btn-info" type="button"
								class="btn btn-success" tooltip="Reset" ng-click="resetButton()">
								<i class="fa fa-undo"></i> Reset
							</button>

						</div>


					</div>

				</div>



			</div>



			<div class="table-responsive tableFixed">
				<div class="panel-body" style="width: 155%;">
					<table
						class="  table table-striped table-bordered table-hover dataTable no-footer HeaderFreeze">
						<thead class="dataTables-Main-Head">
						<thead>


							<tr>
								<th class="sorting width_10 first-col"
									style="background: #42a5f5 !important;" st-sort="dgtktNum">DG
									TKT ID</th>
								<th class="sorting width_10 second-col"
									style="background: #42a5f5 !important;" st-sort="dgtktNum">Mail
									Subject</th>
								<th class="sorting width_20" st-sort="fromMailId">Received
									From</th>
								<th class="sorting width_10" st-sort="receivedDate">Received
									Date</th>
								<th class="sorting width_10" st-sort="status">Ticket Status</th>
								<th class="sorting width_10" st-sort="openBy">Ticket Open
									By</th>
								<th class="sorting width_10" st-sort="openDt">Open Status
									Date/time</th>

								<th class="sorting width_10" st-sort="openBy">Follow-up By</th>
								<th class="sorting width_10" st-sort="openDt">Follow-up On</th>
								<!--         <th class="sorting width_10" st-sort="closeBy">Follow-up Remarks</th>
 -->
								<th class="sorting width_10" st-sort="closeBy">View
									Follow-up Remarks</th>

								<th class="sorting width_10" st-sort="openBy">Approved By</th>
								<th class="sorting width_10" st-sort="openDt">Approved On</th>
								<th class="sorting width_10" st-sort="closeBy">Approved
									Remarks</th>


								<th class="sorting width_10" st-sort="openBy">Rejected By</th>
								<th class="sorting width_10" st-sort="openDt">Rejected On</th>
								<th class="sorting width_10" st-sort="closeBy">Rejected
									Remarks</th>


								<th class="sorting width_10" st-sort="poaby">Pending Owners Approval By</th>
								<th class="sorting width_10" st-sort="poadt">Pending Owners Approval On</th>
								<th class="sorting width_10" st-sort="poarem">Pending Owners Approval Remarks</th>

								<th class="sorting width_10" st-sort="oarby">Owners Approval By</th>
								<th class="sorting width_10" st-sort="oardt">Owners Approval On</th>
								<th class="sorting width_10" st-sort="oarrem">Owners Approval Remarks</th>
								
								
								<th class="sorting width_10" st-sort="tat">TAT</th>
								<!-- <th class="sorting width_10" st-sort="tat">Column for
									Testing</th> -->
								<th class="sorting width_5" st-sort="tat">Action</th>

							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objDistanceItem in displayedCollection">
								<td class="first-col" style="background: #42a5f5 !important;">{{objDistanceItem.dgTktNo}}
								</td>
								<td class="second-col" style="background: #42a5f5 !important;">{{objDistanceItem.subject}}
								</td>
								<td>{{objDistanceItem.fromMailId}}</td>
								<td>{{objDistanceItem.receivedDate}}</td>
								<td>{{objDistanceItem.status}}</td>
								<td>{{objDistanceItem.openBy}}</td>
								<td>{{objDistanceItem.openDt}}</td>

								<td>{{objDistanceItem.follow_by}}</td>
								<td>{{objDistanceItem.follow_date}}</td>
								<!--              <td>{{objDistanceItem.follow_remarks}}</td>
 -->

								<td><span
									ng-if="objDistanceItem.status == 'Following' || objDistanceItem.status == 'Follow'">
										<i class="fa fa-expand"
										data-ng-click="followView(objDistanceItem.dgTktNo)"></i>
								</span></td>

								<td>{{objDistanceItem.approved_by}}</td>
								<td>{{objDistanceItem.approved_date}}</td>
								<td>{{objDistanceItem.approved_remarks}}</td>


								<td>{{objDistanceItem.rejected_by}}</td>
								<td>{{objDistanceItem.rejected_date}}</td>
								<td>{{objDistanceItem.rejected_remarks}}</td>
								
								<td>{{objDistanceItem.poaby}}</td>
								<td>{{objDistanceItem.poadt}}</td>
								<td>{{objDistanceItem.poarem}}</td>
								
								<td>{{objDistanceItem.oarby}}</td>
								<td>{{objDistanceItem.oardt}}</td>
								<td>{{objDistanceItem.oarrem}}</td>


								<td>{{objDistanceItem.tat}}</td>
								<!-- <td>{{objDistanceItem.days}} days :
									{{objDistanceItem.hours}} Hours : {{objDistanceItem.mins}} mins
								</td> -->
								<td class=" td-actions text-center"><security:authorize
										access="hasRole('${form_code}_${delete}')">
										<span ng-if="objDistanceItem.status == 'Pending'"> <i
											class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deleteRow(objDistanceItem.dgTktNo,$index)"></i>
										</span>
									</security:authorize> <span
									ng-if="objDistanceItem.status == 'Following' || objDistanceItem.status == 'Follow'">
										<i class="fa fa-refresh text"
										data-ng-click="follow(objDistanceItem.dgTktNo)"></i>
								</span></td>



								<%-- <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span ng-if = "objDistanceItem.status == 'Saved as draft' ">
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objDistanceItem.dgId,objDistanceItem.status)"></i>
         </span>
        </security:authorize>
         <security:authorize access="hasRole('${form_code}_${delete}')">
         <span ng-if = "objDistanceItem.status == 'Saved as draft' || objDistanceItem.status == 'Requested' ">
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objDistanceItem.dgId,$index)"></i>
         </span>
        </security:authorize>
   
       </td> --%>


							</tr>
						</tbody>
					</table>
				</div>

			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		<!-- end widget content -->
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
   <a href="assets/docs/DG_GOODS_SAMPLE.xlsx" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadVesselCharter()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>

