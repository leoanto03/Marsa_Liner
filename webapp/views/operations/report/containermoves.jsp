<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="transSummaryForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<!-- <div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						  
							<div class="form-group">
								<label class="col-md-5 control-label">ACTIVITY TYPE</label>
								<div class="col-md-7">		
											<selectivity list="activitytypeList"
										property="contmove.activity_type" id="activity_type"
										ng-model="contmove.activity_type" name="activity_type"></selectivity>
									
								</div>
							</div>
													
						</fieldset>
					</div> -->
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Rotation</label>
								<div class="col-md-7">

									<input type="text" class="form-control input-sm"
										name="rotation" id="rotation" ng-model="contmove.rotation" />
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">From Date</label>
								<div class="col-md-7 inputGroupContainer">

									<div class="input-group input-append date">
										<input type="text" class="form-control input-sm" id="dischdt"
											name="dischdt" ng-model="contmove.dischdt" /> <span
											class="input-group-addon add-on"><span
											class="glyphicon glyphicon-calendar"></span></span>
									</div>

								</div>
							</div>


						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Container No.</label>
								<div class="col-md-7">

									<input type="text" class="form-control input-sm"
										name="container_no" id="container_no"
										ng-model="contmove.container_no" />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">To Date</label>
								<div class="col-md-7 inputGroupContainer">

									<div class="input-group input-append date">
										<input type="text" class="form-control input-sm" id="loadt_dt"
											name="loadt_dt" ng-model="contmove.loadt_dt" /> <span
											class="input-group-addon add-on"><span
											class="glyphicon glyphicon-calendar"></span></span>
									</div>

								</div>
							</div>

						</fieldset>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">

								<label class="col-md-5 control-label"> Line Type </label>
								<div class="col-md-7">
									<selectivity list="lineList" ng-model="contmove.line"
										property="contmove.line" id="line" name="line"
										friendly-name="line" form-name="transSummaryForm"></selectivity>
									<!-- <selectivity list="companyList" property="soa.companyCode" id="companyCode" object="companyCode" validation="required" friendly-name="Company" form-name="trialBalanceForm"></selectivity> -->
								</div>
							</div>

							<div class="form-group">

								<label class="col-md-5 control-label"> Shipment Term </label>
								<div class="col-md-7">
									<selectivity list="shipmentTermList"
										ng-model="contmove.shipment_term"
										property="contmove.shipment_term" id="shipment_term"
										name="shipment_term" friendly-name="shipment_term"
										form-name="transSummaryForm"></selectivity>
									<!-- <selectivity list="companyList" property="soa.companyCode" id="companyCode" object="companyCode" validation="required" friendly-name="Company" form-name="trialBalanceForm"></selectivity> -->
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">

								<label class="col-md-5 control-label"> FPOD </label>
								<div class="col-md-7">
									<selectivity list="fpodList" ng-model="contmove.fpod"
										property="contmove.fpod" id="fpod" name="fpod"
										friendly-name="fpod" form-name="transSummaryForm"></selectivity>
									<!-- <selectivity list="companyList" property="soa.companyCode" id="companyCode" object="companyCode" validation="required" friendly-name="Company" form-name="trialBalanceForm"></selectivity> -->
								</div>

							</div>
						</fieldset>
					</div>

				</div>
			</form>
		</div>
		<div class="">
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<div class="content">
						<div class="form-actions">
							<div class="row">
								<div class="col-md-12">
									<security:authorize access="hasRole('${form_code}_${search}')">
										<button class="btn btn-success" type="button"
											ng-click="search() ;isCollapsed=true">
											<i class="fa fa-search"></i> Search
										</button>
									</security:authorize>

									<button class="btn btn-info" type="button" ng-click="reset()">
										<i class="fa fa-undo"></i> Reset
									</button>
									<security:authorize access="hasRole('${form_code}_${upload}')">
										<button class="btn btn-success" type="button"
											ng-click="upload() ;isCollapsed=true">
											<i class="fa fa-excel"></i> Upload
										</button>
									</security:authorize>

									<%-- <security:authorize access="hasRole('${form_code}_${upload}')">
										<button class="btn btn-success" type="button"
											ng-click="exportExcel() ;isCollapsed=true">
											<i class="fa fa-excel"></i>Export Excel
										</button>
									</security:authorize> --%>

									<!-- <button class="btn btn-primary" type="button" data-ng-click="exportExcel()">
        <span class="fa fa-file-excel-o"> Export Excel</span>
         <a id="containerExport" stype="display:none"
					href="filePath/ContainerMoves.xlsx" download="ContainerMoves.xlsx"></a>
		</button> -->

									<button class="btn btn-sm btn-info" id="containerExport"
										ng-click="exportExcel()" ng-disabled="isExportingData">
										<span class="fa fa-file-excel-o">Export Excel</span>
									</button>

									<div class="test"></div>
									<a id="tbnewExport" style="display: none"
										href="filePath/container_movement_sample.txt"
										download="container_movement_sample.txt"></a>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>


		<div>
			<div ng-if="messageHeaderList.length > 0">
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
							<li data-ng-repeat="column in messageHeaderList"
								class="col-sm-3 col-md-3 col-lg-3">
								<div class="row" data-ng-drag="column.isDraggable"
									data-ng-drop="column.isDraggable"
									data-ng-drop-success="onDropComplete($index, $data,$event)"
									data-ng-drag-data="column" style="width: 100%">
									<label class="control-label col-md-8">{{column.title}}
										:</label>
									<div class="col-md-4">
										<label class="i-checks m-b-none checkbox"> <input
											type="checkbox" data-ng-click="getSelectedColumn(column)"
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



			<div class="wrapper-md">
				<div class="panel panel-default panel-default-form">
					<div class="panel-heading panel-heading-form font-bold">
						<ol class="breadcrumb padding-left-0">
							<li><a>CONTAINER MOVES</a></li>
						</ol>
					</div>
					<div class="panel-body " st-table="displayedCollection"
						st-safe-src="rowCollection">
						<%@include file="/views/layout/panel-header.jsp"%>
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>

										<th data-ng-repeat="column in messageHeaderList "
											rowspan={{column.rowspan}} colspan={{column.colspan}}
											data-ng-class={hide:(!column.visible)}><span
											ng-show="column.id!='exp_arrive_date'"
											class="width_7 text-center">{{column.title}}</span> <span
											ng-show="column.id=='exp_arrive_date'"
											class="width_12 text-center">{{column.title}}</span></th>

									</tr>

								</thead>
								<tbody
									ng-repeat="(trindex,objTranslationItem) in displayedCollection"
									ng-if="displayedCollection.length>0">
									<tr>


										<td ng-repeat="column in messageHeaderList"
											data-ng-class={hide:(!column.visible)}>
											{{objTranslationItem[column.id]}}</td>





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
		</div>
		<br> <br>

	</div>
	</form>

	<div class="LoadingIndicator" style="display: none;">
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
				</div>
				<div class="cg-busy-default-text ng-binding">Loading...</div>
			</div>
		</div>
	</div>
</div>
</div>



<script type="text/ng-template" id="ContainerMoveUpload">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
	<a href="filePath/container_movement_sample.txt" download="container_movement_sample.txt">Download sample text file</a>
   <button class="btn btn-info" type="button" ng-click="uploadnewSlotMessage()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
