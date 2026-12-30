<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.font-size-10{
font-size: 13px;
width: 68px;
}

#new {
	font-size: 20px !important;
	    margin: 1px 0px 0px 0px;
    color: rgba(23, 38, 129, 0.83);

}

/* #help_cls { */
/* 	position: absolute; */
/* 	margin-left: 9px; */
/* 	height:100% !important; */
/* 	width:3%; */
/* 	left:23%; */
/* } */
.panel-title{
    font-weight: bold;
    font-size:14px !important;
}

/* div.popover fade bottom in{ */
/*     left: 277.516px !important; */
  
/*     width: 94% !important; */
/*     } */
    
    .popover.bottom{
        width: 100% !important;
            max-width: 400px !important;
    margin-left: -2px !important;
    }
    .popover-title{
    text-align:center;
    font-weight:bold;
    }
</style>
<div class="wrapper-md">
<form class="form-horizontal" name="reportHeaderForm" >
 <div class="panel panel-default panel-default-form"  data-st-table="displayedCollection"  data-st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body jarvis-content "  data-st-table="slotMessageItems"  data-st-safe-src="slotMessageList">
  
   <div class="widget-body ">
   <input type="hidden" value="${form_code}" id="form_code_id">
    
    <div class="form-horizontal">
        <%@include file="/views/operations/loading/report-headerOPD.jsp"%>
      
    </div>
    <div class="form-actions">
     <!--  <div class="row">
     <div class="col-md-12">
      
    <button type="button" id="help_cls" class="btn btn-default ng-scope" data-toggle="popover" title="" data-container="body" data-popover="true" data-html="true" data-placement="bottom" data-content="<div class=&quot;panel-group&quot; id=&quot;accordion&quot; role=&quot;tablist&quot; aria-multiselectable=&quot;true&quot;>
  <div class=&quot;panel panel-success&quot;>
    <div class=&quot;panel-heading&quot; role=&quot;tab&quot; id=&quot;headingOne&quot;>
      <h4 class=&quot;panel-title&quot;>
        <a role=&quot;button&quot; data-toggle=&quot;collapse&quot; data-parent=&quot;#accordion&quot; href=&quot;.collapseOne&quot; aria-expanded=&quot;true&quot; aria-controls=&quot;collapseOne&quot;>
       How to load and Map Car Containers?
        </a>
      </h4>
    </div>
    <div class=&quot;collapseOne collapse&quot; class=&quot;panel-collapse collapse in&quot; role=&quot;tabpanel&quot; aria-labelledby=&quot;headingOne&quot;>
      <div class=&quot;panel-body&quot; >
  &#x2729;  FLS and Slot Message should have the text <b>CARCNT </b>  <br> 
            (FLS &#10140; WO# column, Slot Message &#10140; Remarks column)
     <br>   <br> 
   &#x2729; Container Mapping should be done manually and the containers will be mapped by default based on the text <b>CARCNT</b> in slot Message and FLS.

      </div>
    </div>
 

  </div> 
    </div>  -->   
     
       
        <button class="btn btn-success" ng-click="viewSearch()">
       Search
       </button>
        <button class="btn btn-info ng-scope" ng-click="reset()">
             Reset
        </button>
       
     
      
      </div>
      </div>
      
     </div>
    </div>
    
    <br> <br>
   

    
    <header id="btntoggle" data-role="heading" class="btn btn-default col-sm-12 col-md-12 col-lg-12"  data-ng-click="isCollapsed1 = !isCollapsed1">
    
    </header>
<!-- 		<div data-role="content" class="form-horizontal panel" -->
<!-- 			data-collapse="isCollapsed1"> -->



<!-- 			<table class="table table-striped table-hover dataTable no-footer"> -->
<!-- 				<thead class="dataTables-Main-Head"> -->
<!-- 					<tr> -->

<!-- 						<th class="sorting" st-sort="loadingDate">Date</th> -->
<!-- 						<th class="sorting" st-sort="vesselName">Vessel Name</th> -->
<!-- 						<th class="sorting" st-sort="isFlag">Voyage</th> -->
<!-- 						<th class="sorting" st-sort="owner">POL</th> -->
<!-- 						<th class="sorting" st-sort="imoNumber">No. of Containers</th> -->
<!-- 					</tr> -->
<!-- 				</thead> -->
<!-- 				<tbody class="dataTables-Main-Body"> -->
<!-- 					<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" -->
<!-- 						ng-repeat="list in disCollection1"> -->

<!-- 						<td class="sorting ">{{list.loadingDate}}</td> -->
<!-- 						<td class="sorting ">{{list.vesselName}}</td> -->
<!-- 						<td class="sorting ">{{list.voyageCode}}</td> -->
<!-- 						<td class="sorting ">{{list.pol}}</td> -->
<!-- 						<td class="sorting ">{{list.noOfContainers}}</td> -->
<!-- 					</tr> -->
<!-- 				</tbody> -->
<!-- 			</table> -->

<!-- 			<footer class="panel-footer"> -->
<%-- 				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%> --%>
<!-- 			</footer> -->
<!-- 		</div> -->
		
		
		
		
		
	<div class="panel panel-default panel-default-list" data-collapse="isCollapsed1"
         st-table="displayedCollection" st-safe-src="rowCollection">
        
  
   
   
  	<table class="table table-striped table-hover dataTable no-footer">
				<thead class="dataTables-Main-Head">
					<tr>

						<th class="sorting" st-sort="vesselName">Vessel Name</th>
					    <th class="sorting" st-sort="voyageCode">Voyage</th>
						<th class="sorting" st-sort="pol">POL</th>
						<th class="sorting" st-sort="pod">POD</th>
						<th class="sorting" st-sort="bookingno">Booking No</th>
						<th class="sorting" st-sort="lockingno">Loading No</th>
						<th class="sorting" st-sort="invoiceno">Invoice No</th>
						<th class="sorting" st-sort="customer">Customer</th>
						<th class="sorting" st-sort="billno">Bill No</th>
						<th class="sorting" st-sort="billno">Quotation No</th>
						
					</tr>
				</thead>
				<tbody class="dataTables-Main-Body">
					<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
						ng-repeat="list in displayedCollection">

						<td class="sorting ">{{list.vesselname}}</td>
						<td class="sorting ">{{list.voyageno}}</td>
						<td class="sorting ">{{list.pol}}</td>
						<td class="sorting ">{{list.pod}}</td>
						<td class="sorting ">{{list.bookdetailsid}}</td>
						<td class="sorting ">{{list.loadingid}}</td>
						<td class="sorting ">{{list.invoiceno}}</td>
						<td class="sorting ">{{list.mloname}}</td>
						<td class="sorting ">{{list.billno}}</td>
						<td class="sorting ">{{list.quotationNo}}</td>
					</tr>
				</tbody>
			</table>
    
    <footer class="panel-footer" >
  <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    </footer>
   
   
    </div>
    
    
    


<br> <br>





		
     
    </div> 
  </div>
 </div>
 </form>
</div>

 <div infinite-scroll='loadMore()' infinite-scroll-distance='2'>
    <img ng-repeat='image in images' ng-src='http://placehold.it/225x250&text={{image}}'>
  </div>
   

<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
   <a href="assets/docs/Slot_Message_Sample_New.xls" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadSlotMessage()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
 

 
 <script type="text/javascript">
 $(document).ready(function(){
     $('[data-toggle="popover"]').popover();   
 });
 </script>
