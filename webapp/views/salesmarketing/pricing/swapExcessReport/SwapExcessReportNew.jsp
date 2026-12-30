<style type="text/css">
.ngdialog-content {
	width: 100% !important
}


.nav-justified>li, .nav-tabs.nav-justified>li {
	background-color: #3B8A8A;
}

.tab-content {
	padding: 0px !important;
}

.p-b-50 {
	padding-bottom: 50px !important;
}
.bootstrap-datetimepicker-widget{
 z-index:10000 !important;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
     max-width: 50%;
    width: 50%;
    position: absolute;
    top: 20%;
    left: 7%;
    margin: 0 auto;
}

</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<!--  <div class="panel panel-default panel-default-form"> -->
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="swapExcessRateReportForm"
				role="form" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12" style="display: flex;justify-content: center;margin-left: -3%;">

						<div class="col-sm-6 col-md-4 col-lg-4">
							<fieldset>
							<div class="form-group">
							<div class="col-md-8" style="display: flex;justify-content: flex-end;margin-left: 75%;margin-top: 3%;">
								<div class="radio radio-inline" style="padding-left: 0px;">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0"
										ng_model="swapExcessReport.basedOn" value="MARSALINER" name="basedOn"> <i></i> MARSALINER to Partners
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0"
										ng_model="swapExcessReport.basedOn"  value="Partners" name="basedOn"> <i></i> Partners to MARSALINER
									</label>
								</div>
							</div>
						</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Swap<span style="color: red;">*</span></label>
									<div class="col-md-8">
										<selectivity list="swapList"
											property="swapExcessReport.swapDec" name="swapDec"
											ng-model="swapExcessReport.swapDec"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Cycles</label>
									<div class="col-md-8">
										<selectivity list="cycleList"
											property="swapExcessReport.cycles" name="cycles"
											ng-model="swapExcessReport.cycles"></selectivity>
									</div>
								</div>
							</fieldset>
							</div>
							<div class="col-sm-6 col-md-4 col-lg-4" style="margin-top: 3%;">
							<fieldset>
							<div class="form-group">
							<label class="col-md-4 control-label">Sector</label>
							<div class="col-md-8">
								<selectivity list="sectorList" property="swapExcessReport.sector"
									id="sector" ng-model="swapExcessReport.sector" name="sector" friendly-name="sector"></selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Voyage</label>
							<div class="col-md-8">
								<selectivity list="voyageList" property="swapExcessReport.voyage"
									id="voyage" ng-model="swapExcessReport.voyage" name="voyage" friendly-name="voyage"></selectivity>
							</div>
						</div>
						
						<div class="form-group">
							<label class="col-md-4 control-label">Partners</label>
							<div class="col-md-8">
								<selectivity list="mloList" property="swapExcessReport.partner"
									id="partner" ng-model="swapExcessReport.partner" name="partner" friendly-name="partner"></selectivity>
							</div>
						</div>
							</fieldset>
						</div>
					</div>


				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<security:authorize access="hasRole('${form_code}_${view}')">
								<button class="btn btn-success" ng-click="getSwapExcessReport()">
									<i class="fa fa-search"></i>View Report
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" ng-click="swapExcessExcelExport()"><i class="fa fa-download"> </i>Export Excel
								</button>
								<a id="excelExportSwap" style="display: none" ng-href={{swapExcessReport.filePath}} download={{swapExcessReport.fileName}}></a>
							</security:authorize>
							<button class="btn btn-info" class="btn btn-success" ng-click="openDatePopup()" style="background-color: darkorange;">Excess JV</button>
						</div>
					</div>
				</div>
				<br>
				<div class="row">
					<div class="col-xs-12">
						<div class="panel panel-default panel-default-list"
							st-table="displayedCollection" st-safe-src="rowCollection">
							<div class="col-md-4  p-l-0 p-r-0 pull-right">
								<input type="text" st-search=""
									class="form-control input-sm p-tb-14 bg-white rounded padder"
									placeholder="Search">
							</div>
							<div class="panel-body float-left padding-0">
								<div class="table-responsive ">
									<table
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="sorting width_10" st-sort="swapDec">Swap</th>
												<th class="sorting width_10" st-sort="swapType">Swap
													Type</th>
												<th class="sorting width_5" st-sort="sector">Sector</th>
												<th class="sorting width_10" st-sort="voyage">Voyage</th>
												<th class="sorting width_5" st-sort="pol">POL</th>
												<th class="sorting width_5" st-sort="pod">POD</th>
												<th class="sorting width_5" st-sort="customer">CUSTOMER</th>
												<th class="sorting width_5 text_right" st-sort="teus">TEUS</th>
												<th class="sorting width_5 text_right" st-sort="weight">WEIGHT</th>
												<th class="sorting width_5" st-sort="perTeu">Per Teu</th>
<!-- 												<th class="sorting width_5 text_right" st-sort="excessSwap">Excess -->
<!-- 													Swap</th> -->
											</tr>
										</thead>
										<tbody class="dataTables-Main-Body">
											<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
												ng-repeat="objBean in displayedCollection">

												<td>{{objBean.swapDec}}</td>
												<td>{{objBean.swapType}}</td>
												<td>{{objBean.sector}}</td>
												<td>{{objBean.voyage}}</td>
												<td>{{objBean.pol}}</td>
												<td>{{objBean.pod}}</td>
												<td>{{objBean.customer}}</td>
												<td>{{objBean.teus}}</td>
												<td>{{objBean.weight}}</td>
												<td>{{objBean.perTeu}}</td>
<!-- 												<td>{{objBean.excessSwap}}</td> -->

											</tr>
										</tbody>
									</table>
								</div>
								<footer class="panel-footer panel-footer-list">
									<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
								</footer>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

<script type="text/ng-template" id="estimateacctposting">  
 <div class="wrapper-md">
  <div class="panel-body float-right padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
     <fieldset>
      <legend>JV Date</legend>
      <div class="form-group">
             <label class="col-md-2 control-label line-height-30">JV Date<span style="color:red;">*</span></label>
             <div class="col-md-3">
                <div class="input-group input-append date" id="estimate_approve_Date">
                 <input type="text" class="form-control input-sm" name="approvedDt" id="approvedDt"
                 ng-model="poplist.jvDate" placeholder='dd/mm/yyyy' />
                 <span class="input-group-addon add-on">
                   <span class="glyphicon glyphicon-calendar"></span>
                 </span>
              </div>
             </div>
          </div>
     </fieldset>
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" ng-click="confirm()">OK</button>
      <button class="btn btn-danger" ng-click="closePopup()">Cancel</button>           
          </div>
        </div>
       </div>
</div>
</div>
</script>