<style type="text/css">
.pi{background-color:#3B8A8A;}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form" style="border: 0px solid Red">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <!--  <div class="panel-body"> -->
  <div class="panel-body">
   <form class="form-horizontal" name="insuranceMasterReportForm" role="form" novalidate method="post">
   <div class="row book-widget-row">
    <div class="col-md-6">
     <div class="form-group">
      <label class="col-md-6 control-label text-right">Owner Type</label>
      <div class="col-md-5">
       <select class="form-control input-sm" ng-model="insuranceMasterReport.ownerType" ng-change="changeOwner(insuranceMasterReport.ownerType)"
        ng-options="owner.ownerCode as owner.ownerName for owner in ownerList" name="Owner Name" friendly-name="Owner Name"
       ></select>
      </div>
     </div>
    </div>
     <div class="col-md-6">
     <div class="form-group">
      <label class="col-sm-4 control-label text-right">Vessel</label>
      <div class="col-sm-5">
       <selectivity list="vesselList" property="insuranceMasterReport.vesselCode" ng-model="insuranceMasterReport.vesselCode"
      form-name="insuranceMasterReportForm" name="Vessel" friendly-name="Vessel"
       ></selectivity>
      </div>
     </div>
    </div>
    </div>
    <div class="row book-widget-row m-t-sm">
    <div class="col-md-6">
    <div class="form-group">
      <label class="col-sm-6 control-label text-right">From Date</label>
      <div class="col-sm-5">
   <ng-bs3-datepicker data-ng-model="insuranceMasterReport.fromDate"
       data-ng-change="checkDates(insuranceMasterReport.fromDate,insuranceMasterReport.toDate)" />
    </div>
    </div>
    </div>
      <div class="col-md-6">
    <div class="form-group">
      <label class="col-sm-4 control-label text-right">To Date</label>
      <div class="col-sm-5">
   <ng-bs3-datepicker data-ng-model="insuranceMasterReport.toDate"
       data-ng-change="checkDates(insuranceMasterReport.fromDate,insuranceMasterReport.toDate)" />
    </div>
    </div>
    </div>
    </div>
    <div class="row book-widget-row m-t-sm">
    <div class="col-md-6">
     <div class="form-group">
      <label class="col-md-6 control-label text-right">Insurance Type</label>
      <div class="col-md-5">
        <selectivity list="insurenceTypeList" property="insuranceMasterReport.insuranceType"></selectivity>
      </div>
     </div>
    </div>
    </div>
    </form>
    </div> 
    </div>
   </div>
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
       <button class="btn btn-success" type="button" ng-click="search(insuranceMasterReportForm)">  Search </button> 
         <button id="exportXl" type="submit" class="btn btn-primary btn-m" ng-click="exportData(insuranceMasterReportForm)">Export To Excel</button>
          <a id="tbPdfExport" stype="display:none" href="assets/excelDocument/insuranceMasterReport.xls" download="insuranceMasterReport.xls"></a>
      <button class="btn btn-danger" ng-click="redirectToState('app.insurance.master.list')" type="button">
       <i class="fa fa-close"></i>
       Cancel
      </button>
     </div>
    </div>
   </div>
   
  
   
  <div class="wrapper-md">
	
		<tabset>
			<tab class="pi" heading="H & M"  >
				<div class="panel-body float-left padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
				     <thead class="dataTables-Main-Head">
				      <tr>
				       <th class="sorting width_10" >Vessel Name</th>
				       <th class="sorting width_8" >Broker</th>
				       <th class="sorting width_9" >Insurer</th>
				       <th class="sorting width_10" >From Date</th>
				       <th class="sorting width_10" >To Date</th>
				       <th class="sorting width_9" >Value</th>
				       <th class="sorting width_10" >Increased Value</th>
				       <th class="sorting width_20">Rate War Risk</th>
				       <th class="sorting width_8" >Premium Value</th>
				       <th class="sorting width_6" >Premium Increased Value</th>
				        <th class="sorting width_6" >Premium War Risk</th>
				         <th class="sorting width_6" >Deductibles</th>
				          <th class="sorting width_6">MDAD</th>
				           <th class="sorting width_6">Total</th>
				      
				      </tr>
				     </thead>
				     <tbody class="dataTables-Main-Body">
				      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="hm in rowCollection">
							<td class="text-right">{{hm.vesselName}}</td>
							<td>{{hm.brokerName}}</td>
							<td>{{hm.insurerName}}</td>
							<td>{{hm.fromDate}}</td>
							<td>{{hm.toDate}}</td>
							<td>{{hm.value}}</td>
							<td>{{hm.increasedValue}}</td>
							<td>{{hm.rateWarRisk}}</td>
							<td>{{hm.premiumValue}}</td>
							<td>{{hm.premiumIncreasedValue}}</td>
							<td>{{hm.premiumWarRisk}}</td>
							<td>{{hm.deductibles}}</td>
							<td>{{hm.MDAD}}</td>
							<td>{{hm.total}}</td>
						</tr>
				     </tbody>
				    </table>
				   </div>
				  </div>
			</tab>
			
			
			<tab class="pi" heading="P & I"  >
				<div class="panel-body float-left padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
				     <thead class="dataTables-Main-Head">
				      <tr>
				       <th class="sorting width_10" >Vessel Name</th>
				       <th class="sorting width_9" >Broker</th>
				       <th class="sorting width_9" >Club</th>
				       <th class="sorting width_10">From Date</th>
				       <th class="sorting width_10" >To Date</th>
				       <th class="sorting width_9">GRT</th>
				       <th class="sorting width_10" >Rate</th>
				       <th class="sorting width_20" >XS Loss</th>
				       <th class="sorting width_8">Adjustment</th>
				       <th class="sorting width_6" >PniPremium</th>
				        <th class="sorting width_10" >Total Fdnd Pni Premium</th>
				       <th class="sorting width_20" >Collision Claims</th>
				       <th class="sorting width_8" >Fixed  floating Objects</th>
				       <th class="sorting width_6" >Cargo Claims</th>
				        <th class="sorting width_20" >Crew Claims</th>
				       <th class="sorting width_8" >All Other Claims</th>
				      </tr>
				     </thead>
				     
				     <tbody class="dataTables-Main-Body">
				      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="pi in rowCollection1">
				      
				       <td class="text-right">{{pi.vesselName}}</td>
				       <td>{{pi.brokerName}}</td>
				       <td>{{pi.clubName}}</td>
				       <td>{{pi.fromDate}}</td>
				       <td>{{pi.toDate}}</td>
				       <td>{{pi.grt}}</td>
				       <td>{{pi.rate}}</td>
				       <td>{{pi.xsLoss}}</td>
				       <td >{{pi.adjustment}}</td>
				        <td>{{pi.pniPremium}}</td>
				       <td>{{pi.totalFdndPniPremium}}</td>
				       <td>{{pi.collisionClaims}}</td>
				       <td>{{pi.fixednfloatingObjects}}</td>
				       <td>{{pi.cargoClaims}}</td>
				       <td>{{pi.crewClaims}}</td>
				       <td >{{pi.allOtherClaims}}</td>
                       
				      </tr>
				     </tbody>
				    </table>
				   </div>
				   
				</div>
			</tab>
			
		 
			<tab class="pi" heading="AWRP"  >
				<div class="panel-body float-left padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
				     <thead class="dataTables-Main-Head">
				      <tr>
				       <th class="sorting width_10" >Vessel Name</th>
				       <th class="sorting width_9" >Broker</th>
				       <th class="sorting width_9" >Insurer</th>
				       <th class="sorting width_10">From Date</th>
				       <th class="sorting width_10" >To Date</th>
				       <th class="sorting width_9">count</th>
				       <th class="sorting width_10" >Port Rotation</th>
				       <th class="sorting width_10" >premium</th>
				       
				      </tr>
				     </thead>
				     
				     <tbody class="dataTables-Main-Body">
				      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="awrp in rowCollection2">
				      
				       <td class="text-right">{{awrp.vesselName}}</td>
				       <td>{{awrp.brokerName}}</td>
				       <td>{{awrp.insurerName}}</td>
				       <td>{{awrp.fromDate}}</td>
				       <td>{{awrp.toDate}}</td>
				       <td>{{awrp.count}}</td>
				       <td>{{awrp.portRotation}}</td>
				       <td>{{awrp.premium}}</td>
                       
				      </tr>
				     </tbody>
				    </table>
				   </div>
				   
				</div>
			</tab>
			
			
			<tab class="pi" heading="KNR + LOH"  >
				<div class="panel-body float-left padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
				     <thead class="dataTables-Main-Head">
				      <tr>
				       <th class="sorting width_10" >Vessel Name</th>
				       <th class="sorting width_9" >Broker</th>
				       <th class="sorting width_9" >Insurer</th>
				       <th class="sorting width_10">From Date</th>
				       <th class="sorting width_10" >To Date</th>
				       <th class="sorting width_9">count</th>
				       <th class="sorting width_10" >Port Rotation</th>
				       <th class="sorting width_10" >KNR Premium</th>
				        <th class="sorting width_10" >LOH Premium</th>
				       <th class="sorting width_10" >Total Premium</th>
				      </tr>
				     </thead>
				     
				     <tbody class="dataTables-Main-Body">
				      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="knrLoh in rowCollection3">
				      
				       <td class="text-right">{{knrLoh.vesselName}}</td>
				       <td>{{knrLoh.brokerName}}</td>
				       <td>{{knrLoh.insurerName}}</td>
				       <td>{{knrLoh.fromDate}}</td>
				       <td>{{knrLoh.toDate}}</td>
				       <td>{{knrLoh.count}}</td>
				       <td>{{knrLoh.portRotation}}</td>
				       <td>{{knrLoh.knrPremium}}</td>
                         <td>{{knrLoh.lohPremium}}</td>
                           <td>{{knrLoh.totalPremium}}</td>
				      </tr>
				     </tbody>
				    </table>
				   </div>
				   
				</div>
			</tab>
			
			
				<tab class="pi" heading=" LOH"  >
				<div class="panel-body float-left padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
				     <thead class="dataTables-Main-Head">
				      <tr>
				       <th class="sorting width_10" >Vessel Name</th>
				       <th class="sorting width_9" >No Of Days</th>
				       <th class="sorting width_9" >Amount</th>
				       <th class="sorting width_10">Rate</th>
				       <th class="sorting width_10" >Sum</th>
				       <th class="sorting width_9">Premium</th>
				      </tr>
				     </thead>
				    
				     <tbody class="dataTables-Main-Body">
				      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="loh in rowCollection4">

						<td class="text-right">{{loh.vesselName}}</td>
						<td>{{loh.no_of_days}}</td>
						<td>{{loh.dailyAmount}}</td>
						<td>{{loh.rate}}</td>
						<td>{{loh.sum}}</td>
						<td>{{loh.premium}}</td>

					</tr>
				     </tbody>
				    </table>
				   </div>
				   
				</div>
			</tab>
			
			
			<tab class="pi" heading="CL"  >
				<div class="panel-body float-left padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
				     <thead class="dataTables-Main-Head">
				      <tr>
				       <th class="sorting width_10" >Vessel Name</th>
				       <th class="sorting width_9" >Broker</th>
				       <th class="sorting width_9" >Club</th>
				       <th class="sorting width_10">From Date</th>
				       <th class="sorting width_10" >To Date</th>
				       <th class="sorting width_9">NoOfDays</th>
				       <th class="sorting width_10" >Min No Of Days</th>
				       <th class="sorting width_20" >Rate PNI</th>
				       <th class="sorting width_8">Premium PNI</th>
				       <th class="sorting width_6" >Rate DTHHNM</th>
				        <th class="sorting width_10" >Premium DTHHNM</th>
				       <th class="sorting width_20" >Value FDND</th>
				       <th class="sorting width_8" >Premium FDND</th>
				       <th class="sorting width_6" >Value Bunker</th>
				        <th class="sorting width_20" >Rate Bunker</th>
				       <th class="sorting width_8" >Premium Bunker</th>
				        <th class="sorting width_6" >Total Premium</th>
				        <th class="sorting width_20" >Per Day Premium</th>
				       <th class="sorting width_8" >GRT</th>
				      </tr>
				     </thead>
				     
				     <tbody class="dataTables-Main-Body">
				      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="pi in rowCollection5">
				
				       <td class="text-right">{{pi.vesselName}}</td>
				       <td>{{pi.brokerName}}</td>
				       <td>{{pi.clubName}}</td>
				       <td>{{pi.fromDate}}</td>
				       <td>{{pi.toDate}}</td>
				       <td>{{pi.noOfDays}}</td>
				       <td>{{pi.minNoOfDays}}</td>
				       <td>{{pi.ratePNI}}</td>
				       <td >{{pi.premiumPNI}}</td>
				        <td>{{pi.rateDTHHNM}}</td>
				       <td>{{pi.valueFDND}}</td>
				       <td>{{pi.premiumFDND}}</td>
				       <td>{{pi.valueBunker}}</td>
				       <td>{{pi.rateBunker}}</td>
				       <td>{{pi.premiumBunker}}</td>
				       <td >{{pi.totalPremium}}</td>
				           <td>{{pi.perDayPremium}}</td>
				       <td >{{pi.grt}}</td>
                       
				      </tr>
				     </tbody>
				    </table>
				   </div>
				   
				</div>
			</tab>
			
			<tab class="pi" heading="Class I&II "  >
				<div class="panel-body float-left padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
				     <thead class="dataTables-Main-Head">
				      <tr>
				       <th class="sorting width_10" >Vessel Name</th>
				       <th class="sorting width_9" >Amount</th>
				       <th class="sorting width_9" >Rate</th>
				       <th class="sorting width_10">Premium  </th>
				      </tr>
				     </thead>
				     
				     <tbody class="dataTables-Main-Body">
				      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="pi in rowCollection6">
				
				       <td class="text-right">{{pi.vesselName}}</td>
				       <td>{{pi.dailyAmount}}</td>
				       <td>{{pi.rate}}</td>
				       <td>{{pi.premium}}</td>
				      </tr>
				     </tbody>
				    </table>
				   </div>
				   
				</div>
			</tab>
			
			
			<tab class="pi" heading="Class III "  >
				<div class="panel-body float-left padding-0">
				   <div class="table-responsive ">
				    <table class="table table-striped table-hover dataTable no-footer">
				     <thead class="dataTables-Main-Head">
				      <tr>
				      <th class="sorting width_10" >Vessel Name</th>
				       <th class="sorting width_9" >Amount</th>
				       <th class="sorting width_9" >Rate</th>
				       <th class="sorting width_10">Premium  </th>
				      </tr>
				     </thead>
				     
				     <tbody class="dataTables-Main-Body">
				      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="pi in rowCollection7">
				       <td class="text-right">{{pi.vesselName}}</td>
				       <td>{{pi.dailyAmount}}</td>
				       <td>{{pi.rate}}</td>
				       <td>{{pi.premium}}</td>
				      </tr>
				     </tbody>
				    </table>
				   </div>
				</div>
			</tab>
			
		</tabset>
	</div>
