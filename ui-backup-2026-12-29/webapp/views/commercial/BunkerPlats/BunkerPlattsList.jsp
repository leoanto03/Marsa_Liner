<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.bounce {
	-webkit-animation: bounce 2s infinite;
	animation: bounce 2s infinite;
}
/* Scroll down indicator (bouncing) */
@
-webkit-keyframes bounce { 0%, 20%, 50%, 80%, 100% {
	-webkit-transform: translateY(0);
}

40
%
{
-webkit-transform
:
translateY
(






-30px
)
;
}
60






%
{
-webkit-transform






:






translateY




(






-15px






)




;
}
}
@
-moz-keyframes bounce { 0%, 20%, 50%, 80%, 100% {
	-moz-transform: translateY(0);
}

40






%
{
-moz-transform






:






translateY




(






-30px






)




;
}
60






%
{
-moz-transform






:






translateY




(






-15px






)




;
}
}
@
keyframes bounce { 0%, 20%, 50%, 80%, 100% {
	-webkit-transform: translateY(0);
	-moz-transform: translateY(0);
	-ms-transform: translateY(0);
	-o-transform: translateY(0);
	transform: translateY(0);
}

40






%
{
-webkit-transform






:






translateY




(






-30px






)




;
-moz-transform






:






translateY




(






-30px






)




;
-ms-transform






:






translateY




(






-30px






)




;
-o-transform






:






translateY




(






-30px






)




;
transform






:






translateY




(






-30px






)




;
}
60






%
{
-webkit-transform






:






translateY




(






-15px






)




;
-moz-transform






:






translateY




(






-15px






)




;
-ms-transform






:






translateY




(






-15px






)




;
-o-transform






:






translateY




(






-15px






)




;
transform






:






translateY




(






-15px






)




;
}
}
table th {
	color : black !important;
}
table, th, tr {
	border: 1px solid black !important;
}

td {
	border-bottom: 2px solid #aaa !important;
	font-family: STXinwei;
}

#specialCase {
	background: #fff !important;
	border-bottom: 1px solid white !important;
}

tr:nth-child(odd) {
	background-color: #eeeeee !important;
}

table tr:hover {
	font-weight: 1000;
	background-color: #23b7e56e;
}


.custom-tooltip {
    position: relative;
    display: inline-block;
    cursor: pointer;
}

.custom-tooltip .tooltip-text {
    visibility: hidden;
    width: 250px;
    background-color: black;
    color: white; /* Change this to your desired text color */
    text-align: center;
    border-radius: 6px;
    padding: 5px 0;
    position: absolute;
    z-index: 1;
    bottom: 125%; /* Position above the button */
    left: 50%;
    margin-left: -70px; /* Center the tooltip */
    opacity: 0;
    transition: opacity 0.3s;
}

.custom-tooltip .tooltip-text::after {
    content: "";
    position: absolute;
    top: 100%; /* Arrow pointing down */
    left: 50%;
    margin-left: -5px;
    border-width: 5px;
    border-style: solid;
    border-color: black transparent transparent transparent;
}

.custom-tooltip:hover .tooltip-text {
    visibility: visible;
    opacity: 1;
}

    

</style>
<div class="wrapper-md">

 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a >Commercial</a>
    </li>
    <li>
     <a >Bunker</a>
    </li>
    <li>
     <a >Bunker Platts</a>
    </li>
    <li>
     <a >Bunker Platts</a>
    </li>
   </ol>
  </div>
	<a id="tbbulkUpload" style="display: none"
		href="filePath/Bunker_Platts_Sample.xlsx"
		download="Bunker_Platts_Sample.xlsx"></a> <a id="tbbulkUploadCSV"
		style="display: none" href="filePath/Bunker_Platts_Sample_CSV.csv"
		download="Bunker_Platts_Sample_CSV.csv"></a>
	<tabset justified="true"> 
<tab heading="Platts">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		
		<br>
		
		
		<div class="panel-body" style="max-width : 100%; margin:auto;">
<div class="row book-widget-row">
     <div class="col-sm-12 col-md-3 col-lg-3">
      <fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-3 col-md-offset-1">From Date</label>
										<div class="col-md-7">
											<div class="input-group input-append date" id="fromDateSearch">
											<ng-bs3-datepicker data-ng-model="bunkerPlatts.fromDateFilter" date-format="DD/MM/YYYY " 
												name="fromDateFilter"  id="fromDateSearch"  friendly-name="From Date" />	        					 
											</div>
										</div>
									</div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-3 col-lg-3">
      <fieldset>
									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-3 col-md-offset-1">To Date
             							</label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="toDateSearch">
											<ng-bs3-datepicker data-ng-model="bunkerPlatts.toDateFilter" date-format="DD/MM/YYYY " 
												name="toDateFilter"  id="toDateSearch"  friendly-name="To Date" />
        									     </div>
            								</div>
           							</div>  
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-2 col-lg-2">
       <button class="btn btn-info" type="button" tooltip="Search" ng-click="getList()">
        <i class="fa fa-search"></i>
       </button>
        <button class="btn btn-primary" type="button" ng-click="resetData()" tooltip="Reset" >
         <i class="fa fa-undo"></i> 			
         </button>
        <button class="btn btn-primary" type="button" ng-click="exportExcel()" tooltip="Excel Export" >
         <i class="fa fa-download"></i> Excel Export				
         </button>
         <a id="excelExportBunkerPlatts" style="display:none" ng-href={{bunkerPlatts.filePath}} download={{bunkerPlatts.fileName}}></a>
     </div>         
     <div class="col-sm-12 col-md-4 col-lg-4">
<div class="panel-heading panel-heading-list padding-right-0 padding-left-0" style="background-color: transparent !important;">
 <div class="row  m-n">
  <div class="col-md-12 text-right padding-right-0">
   <div class="row">
    <div class="col-md-6 p-r-3">
     <div class="btn btn-sm btn-info">
      <span ng-click="changeFont(3)" class="inline-block padding-both-side-2">
       <i class="fa fa-font"></i>
      </span>
      <span ng-click="changeFont(1)" class="inline-block padding-both-side-2">
       <i class="fa fa-plus"></i>
      </span>
      <span ng-click="changeFont(2)" class="inline-block padding-both-side-2">
       <i class="fa fa-minus"></i>
      </span>
     </div>
     <button class="btn btn-sm btn-info" ng-click="refresh()">
      <i class="icon-refresh"></i>
     </button>
     <button class="btn btn-sm btn-dark" ng-click="fileDownload()" ng-show="hideDownloadIcon">
      <span class="fa fa-download"></span>
     </button>
     <button class="btn btn-sm btn-success" ng-click="add()" title="Add Platts" ng-hide="hideAddIcon">
      <span class="fa fa-plus"></span>
     </button>     
     <button class="btn btn-sm btn-primary" ng-click="addCalSpclPorts()" title="Add Values for AEJEA/INCOK" ng-hide="hideAddIcon">
      <span class="fa fa-plus"></span>
     </button>   
     <button ng-if="userId=='M001' || userId=='E981'  || userId=='E980'  || userId=='E1280'  || userId=='E1161'|| userId=='E1007' || userId=='E006'" class="btn btn-sm btn-primary custom-tooltip" type="button" ng-click="bunkerDiffTrigger()" style="background-color: red; border-color: red;">
     <i class="fa fa-bolt" aria-hidden="true"></i>
     <span class="tooltip-text">Resending Bunker Difference Alert...!</span>
     </button>

     
     <button class="btn btn-sm btn-danger" ng-click="downloadSamplePdf()" ng-show ="showPdf">
      <span class="fa fa-file-pdf-o"></span>
     </button>
     
     <button class="btn btn-sm btn-info"   id="exportXl" ng-click="excel()" ng-show = "showExcel">
      <span class="fa fa-file-excel-o"></span>
     </button>
    </div>
    <div class="col-md-6  p-l-0">
       <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
    </div>
   </div>
  </div>
 </div>
</div>
    </div>	
    </div>		
		
		
			<div class="col-md-12">
				<div class="panel-body padding-0">
					<div class="table-responsive ">
						
						<table class="table table-striped table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr height="10px">
									<th rowspan="3" class="sorting" st-sort="date" style="background-color : #89d1ffa8 !important; vertical-align: middle;">Date</th><th rowspan="3" id="specialCase"></th>
									<th colspan="4" style="background-color : #89d1ffa8 !important; text-align: center; font-size:17px;">FUJAIRAH</th><th rowspan="3" id="specialCase"></th>
									<th colspan="5" style="background-color : #89d1ffa8 !important; text-align: center; font-size:17px;" width="97">SINGAPORE</th><th rowspan="3" id="specialCase"></th>
									<th colspan="2" style="background-color : #89d1ffa8 !important; text-align: center; font-size:17px;">MUMBAI</th><th rowspan="3" id="specialCase"></th>
									<th colspan="2" style="background-color : #89d1ffa8 !important; text-align: center; font-size:17px;">COLOMBO</th><th rowspan="3" id="specialCase"></th>
									<th colspan="2" style="background-color : #89d1ffa8 !important; text-align: center; font-size:17px;">ALGECIRAS</th><th rowspan="3" id="specialCase"></th>
									<th colspan="2" style="background-color : #89d1ffa8 !important; text-align: center; font-size:17px;">GIBRALTAR</th><th rowspan="3" id="specialCase"></th>
									<th rowspan="3" style="background-color : #89d1ffa8 !important; text-align: center; vertical-align: middle; font-size:17px;">Action</th>
								</tr>
								<tr>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">PUAXP00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">AARKH00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">MFFJD00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">AAXYP00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">PUAFT00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">AALMZ00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">AMFSA00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">MFSPD00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">AAXYO00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">MFDMM00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">MGDMM00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">MFDCL00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">MGDCL00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">MFAGD00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">AARSH00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">MFGBD00</th>
									<th style="background-color : #89d1ffa8 !important; font-size:10px;">AARSU00</th>
								</tr>
								<tr style="white-space: nowrap;">
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">HSFO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">MGO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">VLSFO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">LSMGO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">HSFO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">MGO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">MOPS 0.5</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">VLSFO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">LSMGO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">VLSFO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">LSMGO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">VLSFO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">LSMGO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">VLSFO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">LSMGO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">VLSFO</th>
									<th style="background-color : #89d1ffa8 !important; font-size:12px;">LSMGO</th>
								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-repeat="objPortMasterItem in displayedCollection">
									<td title="dateNo">{{objPortMasterItem.date}}</td>
									<td id="specialCase"></td>
									<td title={{objPortMasterItem.hsfoFUJDiff}}>{{objPortMasterItem.hsfoFUJ}}</td>
									<td title={{objPortMasterItem.mgoFUJDiff}}>{{objPortMasterItem.mgoFUJ}}</td>
									<td title={{objPortMasterItem.vlsfoFUJDiff}}>{{objPortMasterItem.vlsfoFUJ}}</td>
									<td title={{objPortMasterItem.lsmgoFUJDiff}}>{{objPortMasterItem.lsmgoFUJ}}</td>
									<td id="specialCase"></td>
									<td title={{objPortMasterItem.hsfoSINDiff}}>{{objPortMasterItem.hsfoSIN}}</td>
									<td title={{objPortMasterItem.mgoSINDiff}}>{{objPortMasterItem.mgoSIN}}</td>
									<td title={{objPortMasterItem.mopsSINDiff}}>{{objPortMasterItem.mopsSIN}}</td>
									<td title={{objPortMasterItem.vlsfoSINDiff}}>{{objPortMasterItem.vlsfoSIN}}</td>
									<td title={{objPortMasterItem.lsmgoSINDiff}}>{{objPortMasterItem.lsmgoSIN}}</td>
									<td id="specialCase"></td>
									<td title={{objPortMasterItem.vlsfoMUMDiff}}>{{objPortMasterItem.vlsfoMUM}}</td>
									<td title={{objPortMasterItem.lsmgoMUMDiff}}>{{objPortMasterItem.lsmgoMUM}}</td>
									<td id="specialCase"></td>
									<td title={{objPortMasterItem.vlsfoCOLDiff}}>{{objPortMasterItem.vlsfoCOL}}</td>
									<td title={{objPortMasterItem.lsmgoCOLDiff}}>{{objPortMasterItem.lsmgoCOL}}</td>
									<td id="specialCase"></td>
									<td title={{objPortMasterItem.vlsfoALGDiff}}>{{objPortMasterItem.vlsfoALG}}</td>
									<td title={{objPortMasterItem.lsmgoALGDiff}}>{{objPortMasterItem.lsmgoALG}}</td>
									<td id="specialCase"></td>
									<td title={{objPortMasterItem.vlsfoGIBDiff}}>{{objPortMasterItem.vlsfoGIB}}</td>
									<td title={{objPortMasterItem.lsmgoGIBDiff}}>{{objPortMasterItem.lsmgoGIB}}</td>
									<td id="specialCase"></td>
									<td class="width_10 td-actions text-center"><security:authorize
											access="hasRole('${form_code}_${modify}')">
											<span> <i class="fa  fa-pencil text-success text"
												data-ng-click="EditRow(objPortMasterItem.bunkerCode,$index)"></i>
											</span>
										</security:authorize> <security:authorize
											access="hasRole('${form_code}_${delete}')">
											<span> <i class="fa fa-trash-o text-danger-dker text"
												data-ng-click="deleteRow(objPortMasterItem.bunkerCode,$index)"></i>
											</span>
										</security:authorize></td>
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
	</tab>
	
	<%-- <tab heading="FUJAIRAH">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body" style="max-width : 80%; margin:auto;">
			<div class="col-md-12">
				<div class="panel-body padding-0">
					<div class="table-responsive ">
						
						<table class="table table-striped table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr>
									<th rowspan="2" class="sorting width_25" st-sort="date" style="vertical-align: middle;">Date</th><th rowspan="2" id="specialCase"></th>
									<th colspan="2" class="width_20" style="text-align: center">VLSFO (S <=0.5%)</th><th rowspan="2" id="specialCase"></th>
									<th colspan="2" class="width_20" style="text-align: center">HS HFO (S >0.5% & <=3.5%)</th><th rowspan="2" id="specialCase"></th>
									<th colspan="2" class="width_20" style="text-align: center">LS MGO (S <=0.1%)</th><th rowspan="2" id="specialCase"></th>
									<th rowspan="2" class="width_15" style="text-align: center; vertical-align: middle;">Action</th>
								</tr>
								<tr>
									<!-- 	<th class="width_1"><label class="i-checks m-b-none">
										<input type="checkbox" name="post[]"> <i></i>
								</label></th>
									<th class="sorting width_12" st-sort="tenderContract">Bunker Code</th>
								<th class="sorting width_12" st-sort="port">Port</th> -->
									<!-- <th class="sorting width_10" st-sort="lowsulphur" style="background: #8067f6e3 !important">VLSFO
										0.5%</th> -->
									<th class="sorting" st-sort="lowsulphur" style="background: #72dba0c9 !important">Rate</th>
									<th class="sorting" st-sort="lowsulphurdiffStatus" style="background: #e4b74cc4 !important; border-right : 1px solid black !important;">Diff.</th>
									<!-- <th class="sorting width_10" st-sort="highsulphur" style="background: #8067f6e3 !important">HSFO
										380CST</th> -->
									<th class="sorting" st-sort="highsulphur" style="background: #72dba0c9 !important">Rate</th>
									<th class="sorting" st-sort="highsulphurdiffStatus" style="background: #e4b74cc4 !important">Diff.</th>
									<!-- <th class="sorting width_10" st-sort="mgsulphur" style="background: #8067f6e3 !important">LSMGO
										0.1%</th> -->
									<th class="sorting" st-sort="mgsulphur" style="background: #72dba0c9 !important">Rate</th>
									<th class="sorting" st-sort="mgsulphurdiffStatus" style="background: #e4b74cc4 !important">Diff.</th>

									<!-- <th class="sorting width_10" st-sort="mgohighsulphur">MGO
										0.5%</th>
									<th class="sorting width_10" st-sort="mgohighsulphurdiffStatus">Diff.</th> -->
									<!-- 									<th class="sorting width_10" st_sort="sulphurmgo">MGO 0.5%</th> -->
									<!-- 									<th class="sorting width_10" st_sort="sulphurmgodiffStatus">Diff.</th> -->

									<!-- 	<th class="sorting width_10" st-sort="revalidDate">Agreement Details</th> -->
								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-repeat="objPortMasterItem in displayedCollection">
									<!-- 	<td class=""><label class="i-checks m-b-none"> <input
										type="checkbox" name="post[]"> <i></i>
								</label></td>
								<td>{{objPortMasterItem.port}}</td>
 -->
									<td>{{objPortMasterItem.date}}</td>
									<td id="specialCase"></td>
									<td>{{objPortMasterItem.lowsulphur}}</td>
									<td>{{objPortMasterItem.lowsulphurdiffStatus}}
										<i ng-if=" objPortMasterItem.lowsulphurdiffStatus>0" class="fa  fa-caret-up" style="color: #08A333; margin-left: 3px;"></i>
										<i ng-if=" objPortMasterItem.lowsulphurdiffStatus<0" class="fa  fa-caret-down" style="color: #FF0000; margin-left: 3px;"></i>
										<span>
											<div ng-if=" objPortMasterItem.lowsulphurdiffStatus>0"
												class="" style="float: right;">
												<i class="fa  fa-caret-up" style="color: #08A333;"></i>
											</div>
											<div ng-if=" objPortMasterItem.lowsulphurdiffStatus<0"
												class="" style="float: right;">
												<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
											</div>
									</span>
									</td>
									<td id="specialCase"></td>
									<td>{{objPortMasterItem.highsulphur}}</td>
									<td>{{objPortMasterItem.highsulphurdiffStatus}}
										<i ng-if="objPortMasterItem.highsulphurdiffStatus>0" class="fa  fa-caret-up" style="color: #08A333; margin-left: 3px;"></i>
										<i ng-if="objPortMasterItem.highsulphurdiffStatus<0" class="fa  fa-caret-down" style="color: #FF0000; margin-left: 3px;"></i>
									<span>
											<div ng-if=" objPortMasterItem.highsulphurdiffStatus>0"
												class="" style="float: right;">
												<i class="fa  fa-caret-up" style="color: #08A333;"></i>
											</div>
											<div ng-if=" objPortMasterItem.highsulphurdiffStatus<0"
												class="" style="float: right;">
												<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
											</div>
									</span>
									</td>
									<td id="specialCase"></td>
									<td>{{objPortMasterItem.mgsulphur}}</td>
									<td>{{objPortMasterItem.mgsulphurdiffStatus}}
										<i ng-if="objPortMasterItem.mgsulphurdiffStatus>0" class="fa  fa-caret-up" style="color: #08A333; margin-left: 3px;"></i>
										<i ng-if="objPortMasterItem.mgsulphurdiffStatus<0" class="fa  fa-caret-down" style="color: #FF0000; margin-left: 3px;"></i>
										<span>
											<div ng-if=" objPortMasterItem.mgsulphurdiffStatus>0"
												class="" style="float: right;">
												<i class="fa  fa-caret-up" style="color: #08A333;"></i>
											</div>
											<div ng-if=" objPortMasterItem.mgsulphurdiffStatus<0"
												class="" style="float: right;">
												<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
											</div>
									</span>
									</td>
									<td>{{objPortMasterItem.mgohighsulphur}}</td>
									<td>{{objPortMasterItem.mgohighsulphurdiffStatus}}<span>
											<div ng-if=" objPortMasterItem.mgohighsulphurdiffStatus>0"
												class="" style="float: right;">
												<i class="fa  fa-caret-up" style="color: #08A333;"></i>
											</div>
											<div ng-if=" objPortMasterItem.mgohighsulphurdiffStatus<0"
												class="" style="float: right;">
												<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
											</div>
									</span>
									</td>
									<!-- 									<td>{{objPortMasterItem.sulphurmgo}}</td> -->
									<!-- 									<td>{{objPortMasterItem.sulphurmgodiffStatus}}<span> -->
									<!-- 											<div ng-if=" objPortMasterItem.sulphurmgodiffStatus>0" -->
									<!-- 												class="" style="float: right;"> -->
									<!-- 												<i class="fa  fa-caret-up" style="color: #08A333;"></i> -->
									<!-- 											</div> -->
																				<div ng-if=" objPortMasterItem.sulphurmgodiffStatus<0"
									<!-- 												class="" style="float: right;"> -->
									<!-- 												<i class="fa  fa-caret-down" style="color: #FF0000;"></i> -->
									<!-- 											</div> -->
									<!-- 									</span> -->
									<!-- 									</td> -->
									<td id="specialCase"></td>
									<td class="width_10 td-actions text-center"><security:authorize
											access="hasRole('${form_code}_${modify}')">
											<span> <i class="fa  fa-pencil text-success text"
												data-ng-click="EditRow(objPortMasterItem.bunkerCode,$index)"></i>
											</span>
										</security:authorize> <security:authorize
											access="hasRole('${form_code}_${delete}')">
											<span> <i class="fa fa-trash-o text-danger-dker text"
												data-ng-click="deleteRow(objPortMasterItem.bunkerCode,$index)"></i>
											</span>
										</security:authorize></td>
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
	</tab> <tab heading="SINGAPORE">
	<div class="panel panel-default panel-default-list"
		st-table="newdisplayedCollection" st-safe-src="newCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body" style="max-width : 90%; margin:auto;">
			<div class="col-md-12">
				<div class="panel-body float-left padding-0">
					<div class="table-responsive ">
						<table class="table table-striped table-hover dataTable no-footer">

							<thead class="dataTables-Main-Head">
								<tr>
									<th rowspan="2" class="sorting width_25" st-sort="date" style="vertical-align: middle;">Date</th><th rowspan="2" id="specialCase"></th>
									<th colspan="2" class="width_12.5" style="text-align: center">VLSFO (S <=0.5%)</th><th rowspan="2" id="specialCase"></th>
									<th colspan="2" class="width_12.5" style="text-align: center">HS HFO (S >0.5% & <=3.5%)</th><th rowspan="2" id="specialCase"></th>
									<th colspan="2" class="width_12.5" style="text-align: center">LS MGO (S <=0.1%)</th><th rowspan="2" id="specialCase"></th>
									<th colspan="2" class="width_12.5" style="text-align: center">MOPS FO 0.5%</th><th rowspan="2" id="specialCase"></th>
									<th rowspan="2" class="width_15" style="text-align: center; vertical-align: middle;">Action</th>
								</tr>
								<tr>
									<!-- <th class="width_1"><label class="i-checks m-b-none">
										<input type="checkbox" name="post[]"> <i></i>
								</label></th>
									<th class="sorting width_12" st-sort="tenderContract">Bunker Code</th>
								<th class="sorting width_12" st-sort="port">Port</th> -->
									<th class="sorting width_10" st-sort="lowsulphur" style="background: #72dba0c9 !important">Rate</th>
									<th class="sorting width_10" st-sort="lowsulphurdiffStatus" style="background: #e4b74cc4 !important">Diff.</th>
									<th class="sorting width_10" st-sort="highsulphur" style="background: #72dba0c9 !important">Rate</th>
									<th class="sorting width_10" st-sort="highsulphurdiffStatus" style="background: #e4b74cc4 !important">Diff.</th>
									<th class="sorting width_10" st-sort="mgsulphur" style="background: #72dba0c9 !important">Rate</th>
									<th class="sorting width_10" st-sort="mgsulphurdiffStatus" style="background: #e4b74cc4 !important">Diff.</th>
									<!-- <th class="sorting width_10" st-sort="mgohighsulphur">MGO
										0.5%</th>
									<th class="sorting width_10" st-sort="mgohighsulphurdiffStatus">Diff.</th> -->
									<!-- 								    <th class="sorting width_08" st_sort="sulphurmgo">MGO 0.5%</th> -->
									<!-- 									<th class="sorting width_10" st_sort="sulphurmgodiffStatus">Diff.</th>								 -->

									<!-- <th class="sorting width_08" st-sort="goppmsulphur">MOPS
										GO 10PPM</th>
									<th class="sorting width_08" st-sort="goppmsulphurdiffStatus">Diff.</th> -->
									<th class="sorting width_10" st-sort="mopssulphur" style="background: #72dba0c9 !important">Rate</th>
									<th class="sorting width_10" st-sort="mopssulphurdiffStatus" style="background: #e4b74cc4 !important">Diff.</th>




									<!-- 	<th class="sorting width_10" st-sort="revalidDate">Agreement Details</th> -->

								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-repeat="objPortMasterItem in newdisplayedCollection">
									<!-- <td class=""><label class="i-checks m-b-none"> <input
										type="checkbox" name="post[]"> <i></i>
								</label></td>
								<td>{{objPortMasterItem.port}}</td> -->

									<td>{{objPortMasterItem.date}}</td>
									<td id="specialCase"></td>
									<td>{{objPortMasterItem.lowsulphur}}</td>
									<td>{{objPortMasterItem.lowsulphurdiffStatus}}
										<i ng-if=" objPortMasterItem.lowsulphurdiffStatus>0" class="fa  fa-caret-up" style="color: #08A333; margin-left: 3px;"></i>
										<i ng-if=" objPortMasterItem.lowsulphurdiffStatus<0" class="fa  fa-caret-down" style="color: #FF0000; margin-left: 3px;"></i>
									<span>
											<div ng-if=" objPortMasterItem.lowsulphurdiffStatus>0"
												class="" style="float: right;">
												<i class="fa  fa-caret-up" style="color: #08A333;"></i>
											</div>
											<div ng-if=" objPortMasterItem.lowsulphurdiffStatus<0"
												class="" style="float: right;">
												<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
											</div>
									</span>
									</td>
									<td id="specialCase"></td>
									<td>{{objPortMasterItem.highsulphur}}</td>
									<td>{{objPortMasterItem.highsulphurdiffStatus}}
										<i ng-if=" objPortMasterItem.highsulphurdiffStatus>0" class="fa  fa-caret-up" style="color: #08A333; margin-left: 3px;"></i>
										<i ng-if=" objPortMasterItem.highsulphurdiffStatus<0" class="fa  fa-caret-down" style="color: #FF0000; margin-left: 3px;"></i>
									<span>
											<div ng-if=" objPortMasterItem.highsulphurdiffStatus>0"
												class="" style="float: right;">
												<i class="fa  fa-caret-up" style="color: #08A333;"></i>
											</div>
											<div ng-if=" objPortMasterItem.highsulphurdiffStatus<0"
												class="" style="float: right;">
												<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
											</div>
									</span>
									</td>
									<td id="specialCase"></td>
									<td>{{objPortMasterItem.mgsulphur}}</td>
									<td>{{objPortMasterItem.mgsulphurdiffStatus}}
										<i ng-if=" objPortMasterItem.mgsulphurdiffStatus>0" class="fa  fa-caret-up" style="color: #08A333; margin-left: 3px;"></i>
										<i ng-if=" objPortMasterItem.mgsulphurdiffStatus<0" class="fa  fa-caret-down" style="color: #FF0000; margin-left: 3px;"></i>
									<span>
											<div ng-if=" objPortMasterItem.mgsulphurdiffStatus>0"
												class="" style="float: right;">
												<i class="fa  fa-caret-up" style="color: #08A333;"></i>
											</div>
											<div ng-if=" objPortMasterItem.mgsulphurdiffStatus<0"
												class="" style="float: right;">
												<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
											</div>
									</span>
									</td>
									<td id="specialCase"></td>
									<td>{{objPortMasterItem.mgohighsulphur}}</td>
									<td>{{objPortMasterItem.mgohighsulphurdiffStatus}}<span>
											<div ng-if=" objPortMasterItem.mgohighsulphurdiffStatus>0"
												class="" style="float: right;">
												<i class="fa  fa-caret-up" style="color: #08A333;"></i>
											</div>
											<div ng-if=" objPortMasterItem.mgohighsulphurdiffStatus<0"
												class="" style="float: right;">
												<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
											</div>
									</span>
									</td>
									<!-- 									<td>{{objPortMasterItem.sulphurmgo}}</td> -->
									<!-- 									<td>{{objPortMasterItem.sulphurmgodiffStatus}}<span> -->
									<!-- 											<div ng-if=" objPortMasterItem.sulphurmgodiffStatus>0" -->
									<!-- 												class="" style="float: right;"> -->
									<!-- 												<i class="fa  fa-caret-up" style="color: #08A333;"></i> -->
									<!-- 											</div> -->
																				<div ng-if=" objPortMasterItem.sulphurmgodiffStatus<0"
									<!-- 												class="" style="float: right;"> -->
									<!-- 												<i class="fa  fa-caret-down" style="color: #FF0000;"></i> -->
									<!-- 											</div> -->
									<!-- 									</span> -->
									<!-- 									</td>								 -->

									<td>{{objPortMasterItem.goppmsulphur}}</td>
									<td>{{objPortMasterItem.goppmsulphurdiffStatus}}<span>
											<div ng-if=" objPortMasterItem.goppmsulphurdiffStatus>0"
												class="" style="float: right;">
												<i class="fa  fa-caret-up" style="color: #08A333;"></i>
											</div>
											<div ng-if=" objPortMasterItem.goppmsulphurdiffStatus<0"
												class="" style="float: right;">
												<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
											</div>
									</span>
									</td>
									<td>{{objPortMasterItem.mopssulphur}}</td>
									<td>{{objPortMasterItem.mopssulphurdiffStatus}}
										<i ng-if=" objPortMasterItem.mopssulphurdiffStatus>0" class="fa  fa-caret-up" style="color: #08A333; margin-left: 3px;"></i>
										<i ng-if=" objPortMasterItem.mopssulphurdiffStatus<0" class="fa  fa-caret-down" style="color: #FF0000; margin-left: 3px;"></i>
									<span>
											<div ng-if=" objPortMasterItem.mopssulphurdiffStatus>0"
												class="" style="float: right;">
												<i class="fa  fa-caret-up" style="color: #08A333;"></i>
											</div>
											<div ng-if=" objPortMasterItem.mopssulphurdiffStatus<0"
												class="" style="float: right;">
												<i class="fa  fa-caret-down" style="color: #FF0000;"></i>
											</div>
									</span>
									</td>
									<td id="specialCase"></td>
									<td class="width_10 td-actions text-center"><security:authorize
											access="hasRole('${form_code}_${modify}')">
											<span> <i class="fa  fa-pencil text-success text"
												data-ng-click="EditRow(objPortMasterItem.bunkerCode,$index)"></i>
											</span>
										</security:authorize> <security:authorize
											access="hasRole('${form_code}_${delete}')">
											<span> <i class="fa fa-trash-o text-danger-dker text"
												data-ng-click="deleteRow(objPortMasterItem.bunkerCode,$index)"></i>
											</span>
										</security:authorize></td>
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
	</tab> --%>
	<%-- <tab heading="VLSFO"> <%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
	<style>
    .table-container {
        max-height: 310px; /* Set the maximum height for the table */
        overflow-y: auto;  /* Enable vertical scrolling */
    }
    .table-container table {
        min-height: 200px; /* Set the minimum height for the table */
    }
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-table="displayedCollectionVLSFO"
		st-safe-src="searchListVLSFO">
			<div class="panel-heading panel-heading-form font-bold"  style="background-color: #42a5f5">
				<ol class="breadcrumb padding-left-0">
					<li><a> Commercial </a></li>
					<li><a>Bunker Platts</a></li>
					<li><a>VLSFO</a></li>
				</ol>
			</div>
		<div class="panel panel-default">
			<div class="panel-body">
			<div class="row book-widget-row" style="margin-left: 15%;">
						<div class="col-sm-12 col-md-6 col-lg-6	">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-2">From Date <span
										style="color: red;">*</span></label>
									<div class="col-md-5 control-label">
										<ng-bs3-datepicker data-ng-model="bunkerPlatt.fromdatevlsfo"
											date-format="DD/MM/YYYY" name="fromdatevlsfo" id="fromDatevlsfo" />
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-2">To Date <span
										style="color: red;">*</span></label>
									<div class="col-md-5 control-label">
										<ng-bs3-datepicker data-ng-model="bunkerPlatt.toDatevlsfo"
											date-format="DD/MM/YYYY" name="toDatevlsfo" id="toDatevlsfo" />
									</div>
								</div>
							</fieldset>
						</div>

					</div>

					<div class="form-actions">
						<div class="row">
							<div class="col-md-12 ">
								<button class="btn btn-success" ng-click="viewReportVLSFO()">
									<i class="fa fa-search"></i>View
								</button>
								<button class="btn btn-primary" ng-click="exportReportVLSFO()">
									<i class="fa fa-upload"></i>Excel Export
								</button>
								<a id="excelExportVLSFO" style="display: none"
									ng-href={{bunkerPlatt.filePath}}
									download={{bunkerPlatt.fileName}}></a>
							</div>
						</div>
					</div>
					<br>
				<div class="table-container" ng-if="showtableVLSFO">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead>
						<tr>
							<th class="width_5 text-center"
								ng-repeat="(trIndex,row) in colModelsvlsfo track by trIndex"><span>{{row}}</span>
							</th>
						</tr>

					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="(sIndex,coun) in colValuesvlsfo track by sIndex">
							<td ng-repeat="(cIndex,co) in coun track by cIndex"><span
								tooltip="{{co}}" class="text-center tool-tip-span"
								style="color: black; display: block;">{{co}}</span></td>
						</tr>
					</tbody>

					</table>


				</div>
				<br>
				<div ng-if="showtableVLSFO">
						<table
									class="table table-striped table-hover dataTable no-footer">
									<thead class="dataTables-Main-Head">
										<tr>
										<th class="width_5 text-center"><span>Ports</span></th>
										<th class="width_5 text-center"><span>Average Rates</span></th>
									</tr>
									</thead>
									<tbody class="dataTables-Main-Body">
										<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="(sIndex,avg) in displayedCollectionVLSFO track by sIndex">
											<td ng-repeat="(cIndex,co) in avg track by cIndex">
											<span tooltip = "{{co}}" class= "text-center tool-tip-span" style = "color:black;display: block;">{{co}}</span>
											</td>
										</tr>
										<tr x-ng-show="showEmptyLabel">
											<td colspan="6" class="text-center">No Records Found</td>
										</tr>
									</tbody>
						</table>
						</div>
			</div>
		</div>
	</div>
</div>	
</tab>
	<tab heading="LS MGO"> <%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
	<style>
    .table-container {
        max-height: 310px; /* Set the maximum height for the table */
        overflow-y: scroll; /* Enable vertical scrolling */
    }
    .table-container table {
        min-height: 200px; /* Set the minimum height for the table */
    }
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"  st-table="displayedCollectionLSMGO"
		st-safe-src="searchListLSMGO">
			<div class="panel-heading panel-heading-form font-bold" style="background-color: #42a5f5">
				<ol class="breadcrumb padding-left-0">
					<li><a> Commercial </a></li>
					<li><a>Bunker Platts</a></li>
					<li><a>LSMGO</a></li>
				</ol>
			</div>
			<div class="panel panel-default">
			<div class="panel-body">
			<div class="row book-widget-row" style="margin-left: 15%;">
						<div class="col-sm-12 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-2">From Date <span
										style="color: red;">*</span></label>
									<div class="col-md-5 control-label">
										<ng-bs3-datepicker data-ng-model="bunkerPlatt.fromdate"
											date-format="DD/MM/YYYY" name="fromdate" id="fromDate" />
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-2">To Date <span
										style="color: red;">*</span></label>
									<div class="col-md-5 control-label">
										<ng-bs3-datepicker data-ng-model="bunkerPlatt.toDate"
											date-format="DD/MM/YYYY" name="todate" id="toDate" />
									</div>
								</div>
							</fieldset>
						</div>

					</div>

					<div class="form-actions">
						<div class="row">
							<div class="col-md-12 ">
								<button class="btn btn-success" ng-click="viewReportLSMGO()">
									<i class="fa fa-search"></i>View
								</button>
								<button class="btn btn-primary" ng-click="exportReportLSMGO()">
									<i class="fa fa-upload"></i>Excel Export
								</button>
								<a id="excelExportLSMGO" style="display: none"
									ng-href={{bunkerPlatt.filePath}}
									download={{bunkerPlatt.fileName}}></a>
							</div>
						</div>
					</div>
					<br>
				<div class="table-container" ng-if="showtableLSMGO">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead>
						<tr>
							<th class="width_5 text-center"
								ng-repeat="(trIndex,row) in colModels track by trIndex"><span>{{row}}</span>
							</th>
						</tr>

					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="(sIndex,coun) in colValues track by sIndex">
							<td ng-repeat="(cIndex,co) in coun track by cIndex"><span
								tooltip="{{co}}" class="text-center tool-tip-span"
								style="color: black; display: block;">{{co}}</span></td>
						</tr>
					</tbody>

					</table>


				</div>
				<br>
				<div ng-if="showtableLSMGO">
						<table
									class="table table-striped table-hover dataTable no-footer">
									<thead class="dataTables-Main-Head">
										<tr>
										<th class="width_5 text-center"><span>Ports</span></th>
										<th class="width_5 text-center"><span>Average Rates</span></th>
									</tr>
									</thead>
									<tbody class="dataTables-Main-Body">
										<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="(sIndex,avg) in displayedCollectionLSMGO track by sIndex">
											<td ng-repeat="(cIndex,co) in avg track by cIndex">
											<span tooltip = "{{co}}" class= "text-center tool-tip-span" style = "color:black;display: block;">{{co}}</span>
											</td>
										</tr>
										<tr x-ng-show="showEmptyLabel">
											<td colspan="6" class="text-center">No Records Found</td>
										</tr>
									</tbody>
						</table>
						</div>
			</div>
		</div>
	</div>
</div> </tab> --%>
<tab ng-if="userId=='M001' || userId=='E006' || userId=='E411' || userId=='E412' || userId=='E981' || userId=='E1007' || userId=='E1161'  " 
heading="Bunker Rate Upload"> <%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default">
			<div class="panel-heading panel-heading-form font-bold" style="background-color: #42a5f5">
				<ol class="breadcrumb padding-left-0">
					<li><a> Commercial </a></li>
					<li><a>Bunker Platts</a></li>
					<li><a>Bunker Rate Upload</a></li>
				</ol>
			</div>
			<div class="panel panel-default">
			<div class="panel-body">
			<div class="row book-widget-row">
						<div class="col-lg-6">
							<div class="col-lg-6" style="margin-left: 77%;">
								<input type="file" class="form-control btn-primary"
									name="pdffile"
									onchange="angular.element(this).scope().uploadFilePDF(this)"
									accept=".pdf" />
							</div>
						</div>
					</div>

					<div class="form-actions">
						<div class="row">
							<div class="col-md-12 ">	
								<button class="btn btn-primary" ng-click="uploadPdfRate()">
									<i class="fa fa-upload"></i>Upload
								</button>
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
			</div>
		</div>
	</div>
</div> </tab>
	 </tabset>
</div>
</div>



<script type="text/ng-template" id="fileModal">

<div class="modal-header"> File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadBunkerFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a href="assets/docs/samplebunker.xlsx" class="control-label">Download sample excel file</a>
 <button class="btn btn-info" type="button" ng-click="uploadBunkerStatement()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>


<script type="text/ng-template" id="fileupload">
<div class="modal-header">File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadbulkFile(this)"  accept=".xls,.xlsx,.xlsm,.csv" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a  ng-click="downloadbulkFileNew()">Download Excel sample file |</a>
<a  ng-click="downloadbulkFileNewCSV()">Download CSV sample file</a>
 <button class="btn btn-info" type="button" ng-click="uploadFile()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>
