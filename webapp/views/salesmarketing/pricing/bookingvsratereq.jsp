<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">

<style>
.table {
	width: 150%;
	max-width: 150%;
	margin-bottom: 20px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row"style="padding-right: 10%;">
					<input type="hidden" value="${form_code}" id="form_code_id">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList"
										property="bookingvsratereq.voyageNo" id="voyage_id"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-1 control-label">POL</label>
							<div class="col-md-7">
								<selectivity list="polList" property="bookingvsratereq.pol"
									id="pol"></selectivity>
							</div>
						</div>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-1 control-label">POD</label>
							<div class="col-md-7">
								<selectivity list="podList" property="bookingvsratereq.pod"
									id="pod"></selectivity>
							</div>
						</div>
					</div>
				</div>
				<div class="row text-center" style="padding-top: 2%;">
					<div class="col-md-12 ">
						<div class="form-group">
							<security:authorize access="hasRole('${form_code}_${search}')">
								<span style="padding-right: 5px;">
									<button class="btn btn-primary" type="button"
										ng-click="viewData()">
										<i class="fa fa-search"></i> Search
									</button><!-- style="color: black !important; border-color: black;" -->
								</span>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${upload}')">
								<span style="padding-right: 5px;">
									<button class="btn btn-success" type="button"
										ng-click="uploadData()">
										<i class="fa fa-upload"></i> Upload File
									</button><!-- style="color: black !important; border-color: black;" -->
								</span>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${export}')">
								<span style="padding-right: 5px;">
									<button class="btn btn-secondary" type="button"
										ng-click="exportData()">
										<i class="fa fa-file-excel-o"></i> Excel Export
									</button><!-- style="border-color: black;" -->
								</span>
								<a id="bookvsRateReqXLExport" style="display: none"
									href={{bookingvsratereq.filePath}}
									download={{bookingvsratereq.fileName}}></a>
							</security:authorize>
							<button class="btn btn-warning" type="reset" style="color: black !important;" 
								ng-click="resetData()">
								<i class="fa fa-undo"></i> Reset
							</button><!-- style="border-color: black; color: black !important; background-color: cornsilk;" -->
						</div>

						<div class="excel"></div>
					</div>
				</div>

				<!-- Row Collection -->
				<div class="wrapper-md">
					<div class="panel panel-default panel-default-form">
						<div class="panel-heading panel-heading-form font-bold">
							<ol class="breadcrumb padding-left-0">
								<li><a>Search Records</a></li>
							</ol>
						</div>
						<div class="panel-body " st-table="displayedCollection"
							st-safe-src="rowCollection">
							<div class="table-responsive ">
								<table id="dt_basic"
									class="table table-striped table-bordered table-hover dataTable no-footer"
									role="grid" aria-describedby="dt_basic_info">
									<thead class="dataTables-Main-Head">
										<tr>
											<th rowspan="2" class="width_10"
												style="text-align: center; vertical-align: middle;">Voyage</th>
											<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">POL</th>
											<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">POD</th>
											<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">FPOD</th>
											<th rowspan="2" class="width_10"
												style="text-align: center; vertical-align: middle;">Customer</th>
											<th rowspan="2" class="width_10"
												style="text-align: center; vertical-align: middle;">Booking
												Id</th>
											<th rowspan="2" class="width_10"
												style="text-align: center; vertical-align: middle;">Booking
												Date</th>
											<th rowspan="2" class="width_10"
												style="text-align: center; vertical-align: middle;">Rate
												Request No.</th>
											<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">M20</th>
											<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">M40</th>
											<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">M45</th>
											<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">D20</th>
												<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">D40</th>
												<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">D45</th>
												<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">R20</th>
												<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">R40</th>
											<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">Total
												TEUS</th>
											<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">Weight</th>
											<th colspan="4" class="width_5"
												style="text-align: center; vertical-align: middle;">OF</th>
											<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">RR
												Created By</th>
											<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">RR
												Remarks</th>
											<th rowspan="2" class="width_5"
												style="text-align: center; vertical-align: middle;">Actions</th>
										</tr>
										<tr>
											<th class="width_5">M20</th>
											<th class="width_5">M40</th>
											<th class="width_5">D20</th>
											<th class="width_5">D40</th>
									</thead>
									<tbody ng-repeat="objTranslationItem in displayedCollection"
										ng-if="displayedCollection.length>0">
										<tr>
											<td class="width_10">{{objTranslationItem.voyageNo}}</td>
											<td class="width_5">{{objTranslationItem.pol}}</td>
											<td class="width_5">{{objTranslationItem.pod}}</td>
											<td class="width_5">{{objTranslationItem.fpod}}</td>
											<td class="width_10">{{objTranslationItem.mlo}}</td>
											<td class="width_10">{{objTranslationItem.bookdtlid}}</td>
											<td class="width_10">{{objTranslationItem.bookingdate}}</td>
											<td class="width_10">{{objTranslationItem.raterequestno}}</td>
											<td class="width_5" style="text-align: right;">{{objTranslationItem.m20}}</td>
											<td class="width_5" style="text-align: right;">{{objTranslationItem.m40}}</td>
											<td class="width_5" style="text-align: right;">{{objTranslationItem.m45}}</td>
											<td class="width_5" style="text-align: right;">{{objTranslationItem.d20}}</td>
											<td class="width_5" style="text-align: right;">{{objTranslationItem.d40}}</td>
											<td class="width_5" style="text-align: right;">{{objTranslationItem.d45}}</td>
											<td class="width_5" style="text-align: right;">{{objTranslationItem.r20}}</td>
											<td class="width_5" style="text-align: right;">{{objTranslationItem.r40}}</td>
											<td class="width_5" style="text-align: right;">{{objTranslationItem.teus}}</td>
											<td class="width_5" style="text-align: right;">{{objTranslationItem.weight}}</td>
											<td class="width_5" style="text-align: right;">{{objTranslationItem.ofmtwenty}}</td>
											<td class="width_5" style="text-align: right;">{{objTranslationItem.ofmforty}}</td>
											<td class="width_5" style="text-align: right;">{{objTranslationItem.ofdtwenty}}</td>
											<td class="width_5" style="text-align: right;">{{objTranslationItem.ofdforty}}</td>
											<td class="width_5">{{objTranslationItem.createdby}}</td>
											<td class="width_5">{{objTranslationItem.remarks}}</td>
											<td class=" td-actions text-center" style="display: flex;">
												<!-- Approve: A in Circle --> <span data-toggle="tooltip"
												data-placement="top" title="Accept"> <span
													class="fa-stack fa-lg"
													data-ng-click="approveRR(objTranslationItem)"
													style="cursor: pointer;"> <i
														class="fas fa-circle fa-stack-1x text-success"></i> <strong
														class="fa-stack-1x fa-inverse" style="font-size: 10px;">A</strong>
												</span>
											</span> <!-- Reject: R in Circle --> <span data-toggle="tooltip"
												data-placement="top" title="Reject"> <span
													class="fa-stack fa-lg"
													data-ng-click="rejectRR(objTranslationItem)"
													style="cursor: pointer;"> <i
														class="fas fa-circle fa-stack-1x text-danger"></i> <strong
														class="fa-stack-1x fa-inverse" style="font-size: 10px;">R</strong>
												</span>
											</span><!-- Update Counter: No. of counts in Circle --> <span data-toggle="tooltip"
												data-placement="top" title="No. of Updates Made"> <span
													class="fa-stack fa-lg"
													style="cursor: pointer;"> <i
														class="fas fa-square fa-stack-2x text-secondary"></i> <strong
														class="fa-stack-1x fa-inverse" style="font-size: 12px;">{{objTranslationItem.updateCount}}</strong>
												</span>
											</span>
											</td>
										</tr>
									</tbody>
								</table>
								<footer class="panel-footer">
									<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
								</footer>
							</div>
						</div>
					</div>
				</div>

			</form>
		</div>
	</div>
</div><!--  <a href="assets/docs/Gfs_Vessel_Cargo_Incident_Summay_Sample.xlsx" class="control-label">Download sample excel file <b style="color: red;font-size: 13px;">New!</b></a> -->
<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" style="background-color: darkgreen;" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
   <button class="btn btn-info" type="button" ng-click="uploadSummary()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
