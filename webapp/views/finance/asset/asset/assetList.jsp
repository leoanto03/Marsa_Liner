<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
			<div class="panel panel-default panel-default-form ">
				<%@include file="/views/layout/panel-header-form.jsp"%>
			</div>
			<!-- /panel-heading -->
			<%-- <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb padding-left-0">
				<li><a> Finance </a></li>
				<li><a>Invoice</a></li>
				<li><a>Invoice View</a></li>
			</ol> -->
		</div> --%>
		</div>
	</div>

	<div class="panel panel-default">
		<div class="panel-heading font-bold">Asset View</div>
		<div class="form-body form-horizontal">
			<div class="row m-t-sm">
				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>


						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Asset
								No.</label>
							<div class="col-md-6">

								<input type="text" data-ng-model="assetViewHeader.assetNo"
									class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
									
								<!-- <selectivity list="assetNoList"
									property="assetViewHeader.assetNo" id="vessel_id"
									object="vesselObj"></selectivity> -->
							</div>
						</div>




						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">Purchase From</label>
							<div class="col-md-6">


								<ng-bs3-datepicker data-ng-model="assetViewHeader.purchaseFrom"
									id="invoiceDate" name="purchaseFrom"
									data-ng-change="checkDatesCL(assetViewHeader.purchaseFrom)"
									friendly-name="Purchase From" validation="required" />

							</div>
						</div>

					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>


						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">Asset Name</label>
							<div class="col-md-6">
							<input type="text" data-ng-model="assetViewHeader.assetName"
									class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
								
<!-- 								<selectivity list="assetNameList"
									property="assetViewHeader.assetName" id="pol"></selectivity>
 -->							</div>
						</div>




						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">Purchase To</label>
							<div class="col-md-6">
								<ng-bs3-datepicker data-ng-model="assetViewHeader.purchaseTo"
									id="invoiceDate" name="purchaseTo"
									data-ng-change="checkDatesCL(assetViewHeader.purchaseTo)"
									friendly-name="Purchase To" validation="required" />
							</div>
						</div>





					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<div class="form-group">
						<label class="col-md-5 control-label">Supplier</label>
						<div class="col-md-6">
							<selectivity list="supplierList"
								property="assetViewHeader.supplierCode"></selectivity>
						</div>
					</div>

					<div class="form-group hidden-group">
						<label class="col-md-5 control-label">Company</label>
						<div class="col-md-6">
							<selectivity list="companyList"
								property="assetViewHeader.companyCode" id="pod"></selectivity>
						</div>
					</div>








				</div>
			</div>
		</div>
		<div align="center">
			<div class="row panel-body">
				<div class="col-md-12 ">
					<security:authorize access="hasRole('${form_code}_${search}')">
						<button class="btn btn-success" type="button"
							data-ng-click="searchAssetDtl();">
							<i class="fa fa-search"></i> Search
						</button>

						<button class="btn btn-info" type="reset" class="btn btn-success"
							ng-click="formreset()">
							<i class="fa fa-undo"> </i>Reset
						</button>


						<a id="TBExport" style="display: none"
							href="filePath/AssetReport.xls" download="AssetReport.xls"></a>
						<button class="btn btn-primary" ng-click="exportExcel()">
							<i class="fa fa-download"> </i>Export Excel
						</button>
						<!-- 
						 		<button class="btn btn-info" style=" background-color: #ec694a; border-color: #ec694a;" ng-click="sendEDI();"  type="button">
        <i class="fa"></i>
        Send EDI
       </button>		 -->
					</security:authorize>
				</div>
			</div>
		</div>
	</div>



	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div
			class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
			<%@include file="/views/layout/panel-header-no-breadcrumb.jsp"%>
		</div>
		<div class="panel-body float-left padding-0"">
			<div class="table-responsive">

				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					role="grid" aria-describedby="dt_basic_info">
					<thead class="dataTables-Main-Head">
						<tr>
							<!-- 							<th class="width_1 text-center table-heading"><label -->
							<!-- 								class="i-checks m-b-none"> <input type="checkbox" -->
							<!-- 									ng-model="selectedAll" -->
							<!-- 									ng-change="checkAll(displayedCollection,selectedAll)"> -->
							<!-- 									<i></i> -->
							<!-- 							</label></th> -->
							<th class="sorting width_10" data-st-sort="assetNo">Asset No</th>
							<th class="sorting width_10" data-st-sort="assetNo">Asset
								Name</th>
							<th class="sorting width_15" data-st-sort="assetNo">Supplier</th>
							<th class="sorting width_15" data-st-sort="assetNo">Dep
								Start date</th>
							<th class="sorting width_20" data-st-sort="assetNo">Dep End
								date</th>
							<th class="width_2 text-center table-heading">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							data-ng-repeat="asset in displayedCollection">
							<!-- 							<td class="text-center"> -->
							<!-- 								<div class="checkbox"> -->
							<!-- 									<label class="i-checks m-b-none"> <input -->
							<!-- 										type="checkbox" ng-model="asset.select" -->
							<!-- 										ng-change="checkSelected(asset.select,asset.id)"><i></i> -->
							<!-- 									</label> -->
							<!-- 								</div> -->
							<!-- 							</td> -->
							<td>{{asset.assetNo}}</td>
							<td>{{asset.assetName}}</td>
							<td>{{asset.supplierName}}</td>
							<td>{{asset.depStartDate}}</td>
							<td>{{asset.depEndDate}}</td>

							<td class=" td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span> <i class="fa  fa-pencil text-success text"
										data-ng-click="editRow(asset)"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(asset)"></i>
									</span>
								</security:authorize></td>
						</tr>
					</tbody>
				</table>
			</div>
			<!-- /table-responsive -->
			<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		<!-- /panel-body -->

	</div>
</div>
