<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
#assetTrackDetails thead tr:first-child {
	color: #000 !important;
	position: absolute !important;
}

#assetTrackDetails tbody tr:first-child td {
	padding-top: 35px !important;
}
.nav-justified>li, .nav-tabs.nav-justified>li {
    background-color: #3B8A8A;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection" >
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
  <tabset justified="true" class="tab-container">  
	<tab heading="Danaos Account" id="Danaos"> <br>	
	<div> <!-- class="table-responsive" st-table="displayedCollection" st-safe-src="rowCollection"> -->
       <table class="table table-striped table-hover dataTable no-footer" st-table="displayedCollection" st-safe-src="rowCollection" >
     	<thead class="dataTables-Main-Head">
   		  <tr>
	   		   <th class="width_3" ng-show="true">Simatech Account Head</th>
	           <th class="width_3 " ng-show="true">Danaos Account Head</th>
          </tr>
  		</thead>
  		<tbody>
  		<tr ng-repeat="danaosAccMapping in displayedCollection">
  			<td>
	             <span class="tool-tip-span">{{danaosAccMapping.iwsAccountHeadName}}</span>
	        </td>
	        <td>
	              <span class="tool-tip-span">{{danaosAccMapping.danaosAccountHeadName}}</span>
	        </td>
	        </tr>
  		</tbody>
  		</table>
  		 <%-- <footer class="panel-footer panel-footer-list">
    		<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
  		 </footer> --%>
  		</div>
  		</tab>
  		<tab heading="Supplier Account" id="Supplier"> <br>	
  		<div> <!-- class="table-responsive" st-table="displayedCollection1" st-safe-src="rowCollection1"> -->
	  		<table class="table table-striped table-hover dataTable no-footer" st-table="displayedCollection1" st-safe-src="rowCollection1">
	     	<thead class="dataTables-Main-Head">
	   		  <tr>
		   		   <th class="width_3"  ng-show="true">Simatech Supplier</th>
		           <th class="width_3"  ng-show="true">Danaos Supplier</th>
	          </tr>
	  		</thead>
	  		<tbody >
	  		<tr ng-repeat="danaosAccMapping in displayedCollection1">
	  			<td>
		             <span class="tool-tip-span">{{danaosAccMapping.iwsSupplierName}}</span>
		        </td>
		        <td>
		              <span class="tool-tip-span">{{danaosAccMapping.danaosSupplierName}}</span>
		        </td>
		        </tr>
	  		</tbody>
	  		</table>
  		
   <!-- </div> -->
   		<%-- <footer class="panel-footer panel-footer-list">
    		<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
  		 </footer> --%>
  		 </div>
  		 </tab>
  </div>
  </div>
  </div>