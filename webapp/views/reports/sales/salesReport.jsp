
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Sales Report</a></li>
				<li><a>Activities</a></li>
			</ol>
		</div>
		<div class="panel-body">

 <ul  class="nav nav-tabs" role="tablist">
                <li><a style="background-color: #cccc10;" ng-click="SetIFrame('Activities')" >
                    Activities</a></li>
                <li><a style="background-color: #cc7110;" ng-click="SetIFrame('Pro_Act_Performance')"
                   >P/A Performance</a></li>
                <li><a style="background-color: #cccc10;" ng-click="SetIFrame('Smoothing_Forecasting')"
                    >Forecasting</a></li>
                <li><a style="background-color: #cc7110;" ng-click="SetIFrame('Cost_Of_Voyage')"
                    >Cost Of Voyage</a></li>
                <li><a style="background-color: #cccc10;" ng-click="SetIFrame('Punctuality')"
                    >Punctuality</a></li>
                <li><a style="background-color: #cc7110;" ng-click="SetIFrame('Cost')" >Cost</a></li>
                <li><a style="background-color: #cccc10;" ng-click="SetIFrame('Performance')"
                    >Performance</a></li>
                <li><a style="background-color: #cc7110;" ng-click="SetIFrame('Sales')" >
                    Sales</a></li>
                <li><a style="background-color: #cccc10;" ng-click="SetIFrame('SystemUpdates')"
                    >System Updates</a></li>
                <li><a style="background-color: #cc7110;" ng-click="SetIFrame('Scoring')" >
                    Scoring</a></li>
                <li><a style="background-color: #cccc10;" ng-click="SetIFrame('TEUS')" >TEUS</a></li>
                <li><a style="background-color: #cc7110;" ng-click="SetIFrame('Milaha')" >Milaha</a></li>
            </ul>
            <div class="tab-content" >
    <div role="tabpanel" class="{{tabclass}}"  ng-show="tab == 'Activities'" >
    
    <div class="page-header">
   <h4 class="text-center"><b>CAPTURE TEAM ACTIVITIES</b> 
    
   </h4>
</div>
    <form name="salesReportForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">BOC'S CODE</label>
								<div class="col-md-7">

									<selectivity list="bocdataList" property="bocCodepro" id="bocCode_id"
										object="salesreport.bocCode"></selectivity>
								</div>
							</div>
						</fieldset>
						
					
					</div>
				</div>
				<div class="row book-widget-row">
				<div class="col-sm-12 col-md-1 col-lg-1">
				</div>
				<div class="col-sm-12 col-md-10 col-lg-10">
				<div id="activityBocData"></div></div>
				<div class="col-sm-12 col-md-1 col-lg-1">
				</div>
				</div>
				
			
				
			</form>
    </div>   
     <div role="tabpanel" class="{{tabclass}}"  ng-show="tab == 'Pro_Act_Performance'" >
    <br>
    <form name="salesReportForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">

									<selectivity list="vesselList" property="actvessel" id="actvessel_id"
										></selectivity>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">Year</label>
								<div class="col-md-7">

									<selectivity list="lastyearList" property="actlastyear" id="actlastyear_id"
										></selectivity>
								</div>
							</div>
						</fieldset>
						
					
					</div>
				</div>
				<div class="page-header">
   <h4 class="text-center"><b>ACTUAL / PROJECTION TEUS PERFORMANCE</b> 
    
   </h4>
</div>
				<div class="row book-widget-row">
				<div class="col-sm-12 col-md-1 col-lg-1">
				</div>
				<div class="col-sm-12 col-md-10 col-lg-10">
				<div id="projecttuesData"></div></div>
				<div class="col-sm-12 col-md-1 col-lg-1">
				</div>
				</div>
				<div class="page-header">
   <h4 class="text-center"><b>ACTUAL / PROJECTION WEIGHT PERFORMANCE</b> 
    
   </h4>
</div>
				<div class="row book-widget-row">
				<div class="col-sm-12 col-md-1 col-lg-1">
				</div>
				<div class="col-sm-12 col-md-10 col-lg-10">
				<div id="projectWeightData"></div></div>
				<div class="col-sm-12 col-md-1 col-lg-1">
				</div>
				</div>
				
			
				
			</form>
    
    </div>    
     <div role="tabpanel" class="{{tabclass}}"  ng-show="tab == 'Smoothing_Forecasting'" >
    <br>
    </div>    
    <div role="tabpanel" class="{{tabclass}}"  ng-show="tab == 'Cost_Of_Voyage'" >
  	<div class="page-header">
   <h4 class="text-center"><b>COST OF VOYAGE</b> 
    
   </h4>
</div>
    <form name="salesReportForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">

									<selectivity list="vesselList" property="costofvessel" id="costofvessel_id"
										></selectivity>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">

									<selectivity list="costofvoyageList" property="costofvoyage" id="costofvoyage_id"
										></selectivity>
								</div>
							</div>
						</fieldset>
						
					
					</div>
				</div>
			
				<div class="row book-widget-row">
				<div class="col-sm-12 col-md-1 col-lg-1">
				</div>
				<div class="col-sm-12 col-md-10 col-lg-10">
				<div id="costofvoyagegraph"></div></div>
				<div class="col-sm-12 col-md-1 col-lg-1">
				</div>
				</div>
				
				
			
				
			</form>
    
  
    </div>
    
    <div role="tabpanel" class="{{tabclass}}"  ng-show="tab == 'Punctuality'" >
    
    <div class="page-header">
   <h4 class="text-center"><b>VESSEL PUNCTUALITY</b> 
    
   </h4>
</div>
    <form name="salesReportForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">

									<selectivity list="vesselList" property="punctvessel" id="punctvessel_id"
										></selectivity>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">Year</label>
								<div class="col-md-7">

									<selectivity list="lastyearList" property="punctyear" id="punctyear_id"
										></selectivity>
								</div>
							</div>
						</fieldset>
						
					
					</div>
				</div>
			
				<div class="row book-widget-row">
				<div class="col-sm-12 col-md-1 col-lg-1">
				</div>
				<div class="col-sm-12 col-md-10 col-lg-10">
				<div id="punctualitygraph"></div></div>
				<div class="col-sm-12 col-md-1 col-lg-1">
				</div>
				</div>
				
				
			
				
			</form>
    
    <div class="page-header">
   <h4 class="text-center"><b>BUNKER PUNCTUALITY</b> 
    
   </h4>
</div>
    <form name="salesReportForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Supplier</label>
								<div class="col-md-7">

									<selectivity list="supplierList" property="bunkersupplier" id="bunkersupplier_id"
										></selectivity>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">Year</label>
								<div class="col-md-7">

									<selectivity list="lastyearList" property="bunkerYear" id="bunkerYear_id"
										></selectivity>
								</div>
							</div>
						</fieldset>
						
					
					</div>
				</div>
			
				<div class="row book-widget-row">
				<div class="col-sm-12 col-md-1 col-lg-1">
				</div>
				<div class="col-sm-12 col-md-10 col-lg-10">
				<div id="bunkerPuncgraph"></div></div>
				<div class="col-sm-12 col-md-1 col-lg-1">
				</div>
				</div>
				
				
			
				
			</form>
    
    <br>
    </div>
      <div role="tabpanel" class="{{tabclass}}"  ng-show="tab == 'Cost'" >
    <br>
    </div>
     <div role="tabpanel" class="{{tabclass}}"  ng-show="tab == 'Performance'" >
    <br>
    </div>
    <div role="tabpanel" class="{{tabclass}}"  ng-show="tab == 'Sales'" >
    <br>
    </div>
     <div role="tabpanel" class="{{tabclass}}"  ng-show="tab == 'SystemUpdates'" >
    <br>
    </div>
     <div role="tabpanel" class="{{tabclass}}"  ng-show="tab == 'TEUS'" >
    <br>
    </div>
      <div role="tabpanel" class="{{tabclass}}"  ng-show="tab == 'Milaha'" >
    <br>
    </div>
    </div>
    
			


		</div>
	</div>



</div>