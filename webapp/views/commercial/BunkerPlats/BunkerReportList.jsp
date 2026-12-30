
<style>
.ngdialog-content {
	width: 100% !important
}

.bounce {
	-webkit-animation: bounce 2s infinite;
	animation: bounce 2s infinite;
}
/* Scroll down indicator (bouncing) */
@-webkit-keyframes bounce {
  0%, 20%, 50%, 80%, 100% {
    -webkit-transform: translateY(0); }
  40% {
    -webkit-transform: translateY(-30px); }
  60% {
    -webkit-transform: translateY(-15px); } }
@-moz-keyframes bounce {
  0%, 20%, 50%, 80%, 100% {
    -moz-transform: translateY(0); }
  40% {
    -moz-transform: translateY(-30px); }
  60% {
    -moz-transform: translateY(-15px); } }
@keyframes bounce {
  0%, 20%, 50%, 80%, 100% {
    -webkit-transform: translateY(0);
    -moz-transform: translateY(0);
    -ms-transform: translateY(0);
    -o-transform: translateY(0);
    transform: translateY(0); }
  40% {
    -webkit-transform: translateY(-30px);
    -moz-transform: translateY(-30px);
    -ms-transform: translateY(-30px);
    -o-transform: translateY(-30px);
    transform: translateY(-30px); }
  60% {
    -webkit-transform: translateY(-15px);
    -moz-transform: translateY(-15px);
    -ms-transform: translateY(-15px);
    -o-transform: translateY(-15px);
    transform: translateY(-15px); } }
</style>

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Commercial</a></li>
				<li><a>Bunker</a></li>
				<li><a>Bunker Platt Report</a></li>

			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="tsreportForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">

					<div class="col-sm-6 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label"> From Date <!--          <span style="color: red;"> *</span> -->
								</label>
								<div class="col-md-5">
									<ng-bs3-datepicker data-ng-model="databank.fromDate"
										date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
										name="Date" id="Date" validation="required"
										friendly-name="Valid From" />
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label"> Port <!--   <span style="color: red;"> *</span> -->
								</label>
								<div class="col-md-5">
									<selectivity list="polList" property="databank.port" id="port"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>

					<div class="col-sm-6 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label"> To Date <!--       <span style="color: red;"> *</span> -->
								</label>
								<div class="col-md-5">
									<ng-bs3-datepicker data-ng-model="databank.toDate"
										date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
										name="Date" id="Date" validation="required"
										friendly-name="Valid From" />
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label"> Type <span
									style="color: green;">(For Excel Export)</span>
								</label>
								<div class="col-md-5">
									<selectivity list="typeList" property="databank.type" id="type"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
				</div>

				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<!--    <button class="btn btn-success" type="button" ng-click="getData()">
           <i class="fa fa-save"></i>
           Submit
          </button> -->

										<button class="btn btn-success" type="button"
											ng-click="getList()">
											<i class="fa fa-search"></i> Search
										</button>
										<!-- 		<button class="btn btn-info" type="button" ng-click="reset()">
											<i class="fa fa-close"></i> Reset
										</button> -->

										<button class="btn btn-primary" type="button"
											data-ng-click="exportExcel()">
											<span class="fa fa-file-excel-o"> Export Excel</span> <a
												id="containerExport" stype="display:none"
												href="filePath/BunkerPlattReport.xls"
												download="BunkerPlattReport.xls"></a>


										</button>


										<!-- 	<button class="btn btn-primary"
											data-ng-click="pendingAssign(tsreportForm);" type="button">
											<i class="fa fa-file-excel-o"></i> PENDING ALLOCATION LOADINGS
										</button>
										
										<button class="btn btn-primary"
											data-ng-click="Mismatching(tsreportForm);" type="button">
											<i class="fa fa-file-excel-o"></i> TRANSHIPMENT FREIGHT TRANSFER A/C -MIS MATCHING
										</button> -->

										<div class="excel"></div>

									</div>
								</div>
							</div>
						</div>
					</div>
				</div>

				<div class="panel-body float-left padding-0"
					st-table="summaryReportList" st-safe-src="rowCollection"
					style="width: 100%">

					<div class="table-responsive ">
						<table
							class="table table-striped table-bordered table-hover dataTable no-footer"
							width="100%" role="grid">

							<thead class="dataTables-Main-Head">
								<tr>

<!-- 									<th class="width_5 text-center" st-sort="bunkerCode">BunkerCode</th> -->
									<th class="width_5 text-center" st-sort="port">Port</th>
									<th class="width_5 text-center" st-sort="date">Date</th>
									<th class="width_5 text-center" st-sort="lowsulphur">VLSFO 0.5%</th>
										<th class="width_5 text-center" st-sort="lowsulphurdiffStatus">Diff.</th>
										
									<th class="width_5 text-center" st-sort="highsulphur">HSFO 380CST</th>
										<th class="width_5 text-center" st-sort="highsulphurdiffStatus">Diff.</th>
										
									<th class="width_5 text-center" st-sort="mgosulphur">
										LSMGO 0.1%</th>
										<th class="width_5 text-center" st-sort="mgosulphurdiffStatus">Diff.</th>
										<th class="width_5 text-center" st-sort="mgohighsulphur">
										MGO 0.5%</th>
										<th class="width_5 text-center" st-sort="mgohighsulphurdiffStatus">Diff.</th>										
<!-- 										<th class="width_5 text-centre" st-sort="sulphurmgo">MGO 0.5%</th> -->
<!-- 										<th class="width_5 text-centre"   st-sort="sulphurmgodiffStatus">Diff.</th>										 -->
										<!-- <th class="sorting width_10" st_sort="goppmsulphur">GOPPM</th>
                                        <th class="sorting width_10" st_sort="goppmsulphurdiffStatus">Diff.</th>
                                        <th class="sorting width_10" st_sort="mopssulphur">MOPS 0.5%</th>
                                         <th class="sorting width_10" st_sort="mopssulphurdiffStatus">Diff.</th> -->
										
	
	
								</tr>
							</thead>

							<tbody class="dataTables-Main-Body">

								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-init="$rowIndex = $index"
									ng-repeat="bookingSummary in summaryReportList">

<!-- 									<td class="width_10  text-center">{{bookingSummary.bunkerCode}}</td> -->
									<td class="width_10  text-center">{{bookingSummary.port}}</td>
									<td class="width_10  text-center">{{bookingSummary.date}}</td>
									<td class="width_10  text-center">{{bookingSummary.lowsulphur}}</td>
									<td class="width_10  text-center">{{bookingSummary.lowsulphurdiffStatus}}<span>
								<div ng-if=" bookingSummary.lowsulphurdiffStatus>0" class="" style="float:right;">
									<i class="fa  fa-caret-up" style="color: #08A333;"></i>
								</div>
								<div ng-if=" bookingSummary.lowsulphurdiffStatus<0" class="" style="float:right;">
									<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
								</div></span></td>
									
									<td class="width_10  text-center">{{bookingSummary.highsulphur}}</td>
									<td class="width_10  text-center">{{bookingSummary.highsulphurdiffStatus}}<span>
								<div ng-if=" bookingSummary.highsulphurdiffStatus>0" class="" style="float:right;">
									<i class="fa  fa-caret-up" style="color: #08A333;"></i>
								</div>
								<div ng-if=" bookingSummary.highsulphurdiffStatus<0" class="" style="float:right;">
									<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
								</div></span></td>
									
									<!--  <td class="width_20  text-center">{{customComm.scontainerno}}</td> -->
									<td class="width_10  text-center">{{bookingSummary.mgosulphur}}</td>
									<td class="width_10  text-center">{{bookingSummary.mgosulphurdiffStatus}}<span>
								<div ng-if=" bookingSummary.mgosulphurdiffStatus>0" class="" style="float:right;">
									<i class="fa  fa-caret-up" style="color: #08A333;"></i>
								</div>
								<div ng-if=" bookingSummary.mgosulphurdiffStatus<0" class="" style="float:right;">
									<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
								</div></span></td>
								<td class="width_10  text-center">{{bookingSummary.mgohighsulphur}}</td>
									<td class="width_10  text-center">{{bookingSummary.mgohighsulphurdiffStatus}}<span>
								<div ng-if=" bookingSummary.mgohighsulphurdiffStatus>0" class="" style="float:right;">
									<i class="fa  fa-caret-up" style="color: #08A333;"></i>
								</div>
								<div ng-if=" bookingSummary.mgohighsulphurdiffStatus<0" class="" style="float:right;">
									<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
								</div></span></td>
<!-- 								<td class="width_10 text-centre">{{bookingSummary.sulphurmgo}}</td>	 -->
<!-- 								<td class="width_10 text-centre" >{{bookingSummary.sulphurmgodiffStatus}}<span> -->
<!-- 								<div ng-if=" bookingSummary.sulphurmgodiffStatus>0" class="" style="float:right;"> -->
<!-- 									<i class="fa  fa-caret-up" style="color: #08A333;"></i> -->
<!-- 								</div> -->
<%-- 								<div ng-if=" bookingSummary.sulphurmgodiffStatus<0" class="" style="float:right;"> --%>
<!-- 									<i class="fa  fa-caret-down" style="color: #FF0000;"></i> -->
<!-- 								</div> -->
<!-- 								</div> -->
<!-- 								</span></td>								 -->
								<%-- <td class="width_10 text-centre">{{bookingSummary.goppmsulphur}}</td>
								<td class="width_10 text-centre" >{{bookingSummary.goppmsulphurdiffStatus}}
								<span>								
								<div ng-if=" bookingSummary.goppmsulphurdiffStatus>0"  class="" style="float:right;">
								<i class="fa  fa-caret-up" style="color: #08A333;"></i>
								</div>								
								<div ng-if=" bookingSummary.goppmsulphurdiffStatus<0" class="" style="float:right;">
									<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
								</div>
								</span>								
								</td>								
								<td class="width_10 text-centre">{{bookingSummary.mopssulphur}}</td>
								<td class="width_10 text-centre" >{{bookingSummary.mopssulphurdiffStatus}} --%>								
								<span>								
								<div ng-if=" bookingSummary.mopssulphurdiffStatus>0"  class="" style="float:right;">
								<i class="fa  fa-caret-up" style="color: #08A333;"></i>
								</div>								
								<div ng-if=" bookingSummary.mopssulphurdiffStatus<0" class="" style="float:right;">
									<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
								</div>
								</span>								
								</td>								
								</tr>

							</tbody>
						</table>
					</div>
					<footer class="panel-footer">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
				</div>
			</form>
		</div>

	</div>
</div>
<script type="text/ng-template" id="bookingsummary">

<div class="modal-header"> Booking Summary Details </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
		     	<tr ng-if="summaryReportList.length > 0">
		         <th class="width_6"  data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
		         </tr>
		     </thead>
	     
	     	<tbody class="tr-tbody" ng-repeat="bookingSummary in lBookingSummary" ng-init="$rowIndex = $index" ng-if="lBookingSummary.length > 0">
		      <tr>
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
		    
	     	</tbody>
		    <tbody ng-repeat="bookingSummary in lBookingSummary" ng-if="lBookingSummary.length < 0">
		       <tr>
		       <td colspan="6" class="text-center">No Records Found</td>
		       </tr>
		    </tbody>
		   
	   </table>
   </div> 
  </div>
 </div> 
</div>
<div class="modal-footer">

 
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>