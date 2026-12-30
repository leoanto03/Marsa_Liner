<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
	 <div class="panel-heading panel-heading-form font-bold">
     <ol class="breadcrumb padding-left-0">
    <li>
     <a> Sales </a>
    </li>
    <li>
     <a>Pricing</a>
    </li>
     <li>
     <a>Tariffs</a>
    </li>
    
   </ol>
  </div>
  	<div class="panel-body">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">

   <%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
   <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
	 <div class="row  m-n">
	  <div class="col-md-4 padding-right-0 padding-left-0 header-with-breadcrumb font-bold" >
	   <state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs>
	   <!-- <p>
	   <button type="button" class="btn btn-success" data-ng-hide="started" data-ng-click="start()">Start Demo</button>
	   <button type="button" class="btn btn-danger" data-ng-show="started" data-ng-click="stop()">Stop Demo</button>
	  </p> -->
	  </div>
	  <div class="col-md-8 text-right padding-right-0">
	   <div class="row">
	    <div class="col-md-8 p-r-3">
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
	     <security:authorize access="hasRole('${form_code}_${upload}')">
	     <button class="btn btn-sm btn-primary" ng-click="excel()" >
	      <span class="fa fa-upload"></span>
	     </button>
	     <a id="exportXl" stype="display:none" href="filePath/Tariffs_GFS.xlsx" download="Tariffs_GFS.xlsx"></a>
	     </security:authorize>
	     <security:authorize access="hasRole('${form_code}_${add}')">
	     <button class="btn btn-sm btn-success" ng-click="add()" ng-hide="hideAddIcon">
	      <span class="fa fa-plus"></span>
	     </button>
	     </security:authorize>
	     
	      
	   	</div>
	    <div class="col-md-4  p-l-0 p-r-0">
	     <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
	    </div>
	   </div>
	  </div>
	 </div>
	</div>
  </div><!-- /panel-heading -->
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
      	<th rowspan=2 class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
       <th rowspan=2 class="sorting width_10" st-sort="costId">Tariff Id</th>
       <th rowspan=2 class="sorting width_10" st-sort="pol">Pol</th>
       <th rowspan=2 class="sorting width_10" st-sort="pod">Pod</th>
       
       <th rowspan=2 class="sorting width_5" st-sort="m20">M20</th>
       <th rowspan=2 class="sorting width_5" st-sort="m40">M40</th>
        <th rowspan=2 class="sorting width_5" st-sort="m45">M45</th>
       
       <th rowspan=2 class="sorting width_5" st-sort="d20">D20</th>
       <th rowspan=2 class="sorting width_5" st-sort="d40">D40</th>
       <th rowspan=2 class="sorting width_5" st-sort="d45">D45</th>
       
       <th rowspan=2 class="sorting width_5" st-sort="r20">R20</th>
       <th rowspan=2 class="sorting width_5" st-sort="r40">R40</th>
       
       <th rowspan=2 class="sorting width_5" st-sort="oogr20">Oogr20</th>
       <th rowspan=2 class="sorting width_5" st-sort="oogr40">Oogr40</th>       
       
       <th rowspan=2 class="sorting width_6" st-sort="imco20">Imco20</th>
       <th rowspan=2 class="sorting width_6" st-sort="imco40">Imco40</th>
       
       <th rowspan=2 class="sorting width_6" st-sort="flexi20">Flexi20</th>
       <th rowspan=2 class="sorting width_6" st-sort="flexi40">Flexi40</th>  
       
       <th rowspan=2 class="sorting width_6" st-sort="di20">Di20</th>
       <th rowspan=2 class="sorting width_6" st-sort="di40">Di40</th> 
              
       <!-- <th colspan=3 class="width_10 text-center" st-sort="">MT</th>
       <th colspan=3 class="width_10 text-center" st-sort="">LDN</th>
       
       <th colspan=2 class="width_10 text-center" st-sort="">RF</th>
       <th colspan=2 class="width_10 text-center" st-sort="">OOG</th>
       
       <th colspan=2 class="width_10 text-center" st-sort="">IMCO</th>
       <th colspan=2 class="width_10 text-center" st-sort="">FLEXI</th>
       <th colspan=2 class="width_10 text-center" st-sort="">DI</th> -->
       
       <th rowspan=2 class="width_5 text-center">Action</th>
      </tr>         
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objtariffItem in displayedCollection">
       <td class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       <td>{{objtariffItem.costId}}</td>
       <td>{{objtariffItem.pol}}</td>
       <td>{{objtariffItem.pod}}</td>
       <td>{{objtariffItem.m20}}</td>
       <td>{{objtariffItem.m40}}</td>
       <td>{{objtariffItem.m40}}</td>
       <td>{{objtariffItem.d20}}</td>
       <td>{{objtariffItem.d40}}</td>
       <td>{{objtariffItem.d45}}</td>
       <td>{{objtariffItem.r20}}</td>
       <td>{{objtariffItem.r40}}</td>
       <td>{{objtariffItem.oogr20}}</td>
       <td>{{objtariffItem.oogr40}}</td>
       <td>{{objtariffItem.imco20}}</td>
       <td>{{objtariffItem.imco40}}</td>
       <td>{{objtariffItem.flexi20}}</td>
       <td>{{objtariffItem.flexi40}}</td>
       <td>{{objtariffItem.di20}}</td>
       <td>{{objtariffItem.di40}}</td>
       <td class="width_05 td-actions text-center">
			   <security:authorize access="hasRole('${form_code}_${modify}')"> 
				<span>
					<i class="fa  fa-pencil text-success text" data-ng-click="editRow(objtariffItem.costId,$index)"></i>
				</span>
			 </security:authorize> 
			  <security:authorize access="hasRole('${form_code}_${delete}')"> 
				<span>
					<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objtariffItem.costId,$index)"></i>
				</span>
			 </security:authorize> 
		</td>
      </tr>
      <tr>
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