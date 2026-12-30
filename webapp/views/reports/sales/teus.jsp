<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>MIS</a>
    </li>
    <li>
     <a>Sales Report</a>
    </li>
    <li>
     <a>TEUS</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form name="salesReportForm" class="form-horizontal" novalidate>
    <div class="page-header">
     <h4 class="text-center">
      <b> TOP 10 TEUS</b>
     </h4>
    </div>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-3 col-lg-3">
      <fieldset>
       <div class="form-group ">
        <label class="col-md-5 control-label">YEAR</label>
        <div class="col-md-7">
         <selectivity list="yearList" property="year" id="Year_id"></selectivity>
        </div>
       </div>
       <div class="form-group ">
        <label class="col-md-5 control-label">MONTH</label>
        <div class="col-md-7">
         <selectivity list="monthList" property="month" id="month_id"></selectivity>
        </div>
       </div>
      
      </fieldset>
     </div>
      <div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="datafunction()">Show</button>
							</div>
							 </div>
     <div class="row book-widget-row">
      <div class="col-sm-12 col-md-1 col-lg-1"></div>
      <div class="col-sm-12 col-md-10 col-lg-10">
       <canvas id="doughnut" class="chart chart-doughnut" chart-data="data" chart-labels="labels" chart-legend="true" chart-colours="colors">
</canvas>
      </div>
      <div class="col-sm-12 col-md-1 col-lg-1"></div>
    
    </div>
   </form>
  </div>
 </div>
</div>
