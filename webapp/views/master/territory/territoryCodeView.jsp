<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<link rel="stylesheet"
	href="https://ajax.googleapis.com/ajax/libs/jqueryui/1.12.1/themes/blitzer/jquery-ui.css"
	type="text/css" />

<style>

.tree {
    background: #f9f9f9;
}

li.parent {
    color: #00020f  !important;
}
.icon-add{
display: inline-block !important;
text-align: left !important;
}

a{
color:  black;

}
 
     #test {
  list-style-type: none;
  margin: 0;
  padding: 0;
}
      
      table, th, td { border: 1px solid black; width:100%;       text-align: center; }
    

#chartofaccounts-tree-left-bar{	
	background: #240e0e; /* Old browsers */
	/* IE9 SVG, needs conditional override of 'filter' to 'none' */
	background: url(data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiA/Pgo8c3ZnIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgd2lkdGg9IjEwMCUiIGhlaWdodD0iMTAwJSIgdmlld0JveD0iMCAwIDEgMSIgcHJlc2VydmVBc3BlY3RSYXRpbz0ibm9uZSI+CiAgPGxpbmVhckdyYWRpZW50IGlkPSJncmFkLXVjZ2ctZ2VuZXJhdGVkIiBncmFkaWVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgeDE9IjAlIiB5MT0iMCUiIHgyPSIwJSIgeTI9IjEwMCUiPgogICAgPHN0b3Agb2Zmc2V0PSIwJSIgc3RvcC1jb2xvcj0iI2UyZTJlMiIgc3RvcC1vcGFjaXR5PSIxIi8+CiAgICA8c3RvcCBvZmZzZXQ9IjUwJSIgc3RvcC1jb2xvcj0iI2RiZGJkYiIgc3RvcC1vcGFjaXR5PSIxIi8+CiAgICA8c3RvcCBvZmZzZXQ9IjUxJSIgc3RvcC1jb2xvcj0iI2QxZDFkMSIgc3RvcC1vcGFjaXR5PSIxIi8+CiAgICA8c3RvcCBvZmZzZXQ9IjEwMCUiIHN0b3AtY29sb3I9IiNmZWZlZmUiIHN0b3Atb3BhY2l0eT0iMSIvPgogIDwvbGluZWFyR3JhZGllbnQ+CiAgPHJlY3QgeD0iMCIgeT0iMCIgd2lkdGg9IjEiIGhlaWdodD0iMSIgZmlsbD0idXJsKCNncmFkLXVjZ2ctZ2VuZXJhdGVkKSIgLz4KPC9zdmc+);
	background: -moz-linear-gradient(top, #240e0e 0%, #240e0e 50%, #240e0e 51%, #240e0e 100%); /* FF3.6+ */
	background: -webkit-gradient(linear, left top, left bottom, color-stop(0%,#240e0e), color-stop(50%,#240e0e), color-stop(51%,#240e0e), color-stop(100%,#240e0e)); /* Chrome,Safari4+ */
	background: -webkit-linear-gradient(top, #240e0e 0%,#240e0e 50%,#240e0e 51%,#240e0e 100%); /* Chrome10+,Safari5.1+ */
	background: -o-linear-gradient(top, #240e0e 0%,#240e0e 50%,#240e0e 51%,#240e0e 100%); /* Opera 11.10+ */
	background: -ms-linear-gradient(top, #240e0e 0%,#240e0e 50%,#240e0e 51%,#240e0e 100%); /* IE10+ */
	background: linear-gradient(to bottom, #240e0e 0%,#240e0e 50%,#240e0e 51%,#240e0e 100%); /* W3C */
	filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#240e0e', endColorstr='#240e0e',GradientType=0 ); /* IE6-8 */
	border: 1px solid rgba(97, 91, 91, 0.26);
	box-shadow: 3px 3px 3px #240e0e;
}
#chartofaccounts-tree1-left-bar{	
	background: #240e0e; /* Old browsers */
	/* IE9 SVG, needs conditional override of 'filter' to 'none' */
	background: url(data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiA/Pgo8c3ZnIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgd2lkdGg9IjEwMCUiIGhlaWdodD0iMTAwJSIgdmlld0JveD0iMCAwIDEgMSIgcHJlc2VydmVBc3BlY3RSYXRpbz0ibm9uZSI+CiAgPGxpbmVhckdyYWRpZW50IGlkPSJncmFkLXVjZ2ctZ2VuZXJhdGVkIiBncmFkaWVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgeDE9IjAlIiB5MT0iMCUiIHgyPSIwJSIgeTI9IjEwMCUiPgogICAgPHN0b3Agb2Zmc2V0PSIwJSIgc3RvcC1jb2xvcj0iI2UyZTJlMiIgc3RvcC1vcGFjaXR5PSIxIi8+CiAgICA8c3RvcCBvZmZzZXQ9IjUwJSIgc3RvcC1jb2xvcj0iI2RiZGJkYiIgc3RvcC1vcGFjaXR5PSIxIi8+CiAgICA8c3RvcCBvZmZzZXQ9IjUxJSIgc3RvcC1jb2xvcj0iI2QxZDFkMSIgc3RvcC1vcGFjaXR5PSIxIi8+CiAgICA8c3RvcCBvZmZzZXQ9IjEwMCUiIHN0b3AtY29sb3I9IiNmZWZlZmUiIHN0b3Atb3BhY2l0eT0iMSIvPgogIDwvbGluZWFyR3JhZGllbnQ+CiAgPHJlY3QgeD0iMCIgeT0iMCIgd2lkdGg9IjEiIGhlaWdodD0iMSIgZmlsbD0idXJsKCNncmFkLXVjZ2ctZ2VuZXJhdGVkKSIgLz4KPC9zdmc+);
	background: -moz-linear-gradient(top, #240e0e 0%, #240e0e 50%, #240e0e 51%, #240e0e 100%); /* FF3.6+ */
	background: -webkit-gradient(linear, left top, left bottom, color-stop(0%,#240e0e), color-stop(50%,#240e0e), color-stop(51%,#240e0e), color-stop(100%,#240e0e)); /* Chrome,Safari4+ */
	background: -webkit-linear-gradient(top, #240e0e 0%,#240e0e 50%,#240e0e 51%,#240e0e 100%); /* Chrome10+,Safari5.1+ */
	background: -o-linear-gradient(top, #240e0e 0%,#240e0e 50%,#240e0e 51%,#240e0e 100%); /* Opera 11.10+ */
	background: -ms-linear-gradient(top, #240e0e 0%,#240e0e 50%,#240e0e 51%,#240e0e 100%); /* IE10+ */
	background: linear-gradient(to bottom, #240e0e 0%,#240e0e 50%,#240e0e 51%,#240e0e 100%); /* W3C */
	filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#240e0e', endColorstr='#240e0e',GradientType=0 ); /* IE6-8 */
	border: 1px solid rgba(97, 91, 91, 0.26);
	box-shadow: 3px 3px 3px #240e0e;
}
#chartofaccounts-tree2-left-bar{	
	background: #240e0e; /* Old browsers */
	/* IE9 SVG, needs conditional override of 'filter' to 'none' */
	background: url(data:image/svg+xml;base64,PD94bWwgdmVyc2lvbj0iMS4wIiA/Pgo8c3ZnIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyIgd2lkdGg9IjEwMCUiIGhlaWdodD0iMTAwJSIgdmlld0JveD0iMCAwIDEgMSIgcHJlc2VydmVBc3BlY3RSYXRpbz0ibm9uZSI+CiAgPGxpbmVhckdyYWRpZW50IGlkPSJncmFkLXVjZ2ctZ2VuZXJhdGVkIiBncmFkaWVudFVuaXRzPSJ1c2VyU3BhY2VPblVzZSIgeDE9IjAlIiB5MT0iMCUiIHgyPSIwJSIgeTI9IjEwMCUiPgogICAgPHN0b3Agb2Zmc2V0PSIwJSIgc3RvcC1jb2xvcj0iI2UyZTJlMiIgc3RvcC1vcGFjaXR5PSIxIi8+CiAgICA8c3RvcCBvZmZzZXQ9IjUwJSIgc3RvcC1jb2xvcj0iI2RiZGJkYiIgc3RvcC1vcGFjaXR5PSIxIi8+CiAgICA8c3RvcCBvZmZzZXQ9IjUxJSIgc3RvcC1jb2xvcj0iI2QxZDFkMSIgc3RvcC1vcGFjaXR5PSIxIi8+CiAgICA8c3RvcCBvZmZzZXQ9IjEwMCUiIHN0b3AtY29sb3I9IiNmZWZlZmUiIHN0b3Atb3BhY2l0eT0iMSIvPgogIDwvbGluZWFyR3JhZGllbnQ+CiAgPHJlY3QgeD0iMCIgeT0iMCIgd2lkdGg9IjEiIGhlaWdodD0iMSIgZmlsbD0idXJsKCNncmFkLXVjZ2ctZ2VuZXJhdGVkKSIgLz4KPC9zdmc+);
	background: -moz-linear-gradient(top, #240e0e 0%, #240e0e 50%, #240e0e 51%, #240e0e 100%); /* FF3.6+ */
	background: -webkit-gradient(linear, left top, left bottom, color-stop(0%,#240e0e), color-stop(50%,#240e0e), color-stop(51%,#240e0e), color-stop(100%,#240e0e)); /* Chrome,Safari4+ */
	background: -webkit-linear-gradient(top, #240e0e 0%,#240e0e 50%,#240e0e 51%,#240e0e 100%); /* Chrome10+,Safari5.1+ */
	background: -o-linear-gradient(top, #240e0e 0%,#240e0e 50%,#240e0e 51%,#240e0e 100%); /* Opera 11.10+ */
	background: -ms-linear-gradient(top, #240e0e 0%,#240e0e 50%,#240e0e 51%,#240e0e 100%); /* IE10+ */
	background: linear-gradient(to bottom, #240e0e 0%,#240e0e 50%,#240e0e 51%,#240e0e 100%); /* W3C */
	filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#240e0e', endColorstr='#240e0e',GradientType=0 ); /* IE6-8 */
	border: 1px solid rgba(97, 91, 91, 0.26);
	box-shadow: 3px 3px 3px #240e0e;
}

.context-menu-list{
	width: 150px !important;
}
.context-menu-list .context-menu-item{
	width: 120px;
	line-height: 13px;
}
.context-menu-list .context-menu-item > span{
word-wrap: break-word;}
.context-menu-item.icon{
	background-position: 3px 3px;
}
.context-menu-item{
	padding: 5px 2px 4px 24px;
}
.chartofacc-ghcode-select{
	width: 165px;
}

.padding{
padding-left: 18px;
font-size: 15px;
}

</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/templates/panel-header-form.jsp"%>
 <!--  <p> {{region1}} {{country1}} {{territoryCode1}} {{year1}} {{month1}}  {{type1}}</p> -->
  <label style="font-size: 15px;">{{region1}}</label> <label class="padding">{{country1}}</label> <label class="padding">{{territoryCode1}}</label><label class="padding">{{year1}}</label><label class="padding">{{month1}}</label><label class="padding">{{type1}}</label>
  <div class="panel-body">
	<form name="creditNoteForm" class="form-horizontal" novalidate>
	
	<!-- tab -->
	 <div id="gfg">
        <ul>
            <li><a href="#gfg1">Actuals</a></li>
            <li><a href="#gfg2">Actuals v/s Outlook</a></li>
             <li><a href="#gfg3">Inactive Customers</a></li>
            <!-- <li class="dropdown">
             <a class="dropdown-toggle" data-toggle="dropdown" href="#">Size Type<span class="caret"></span></a>
              <ul class="dropdown-menu">
               <li><a href="#">Dry</a></li>
               <li><a href="#">Refer</a></li>
               <li><a href="#">All</a></li>                        
             </ul>
           </li> -->
            
        </ul>
  
         <div class="form-group " style="padding-top: 1%;">
		   <label class="col-md-1 control-label">Size Type</span></label>
			<div class="col-md-1">
			  <selectivity list="sizeTypeList" property="territory.sizeType" ng-model="territory.sizeType"
				friendly-name="sizeType" name="sizeType"></selectivity>
               </div>
               
               <!--  <div class="col-md-5" style=" margin-top: 7px;margin-left: 5%;">
                
					<div class="radio radio-inline" style="padding-left: 0px;">
						<label class="i-checks"> <input type="radio"
							class="radiobox style-0" ng_model="territory.activeCust" 
							value="Y" name="activeCust" friendly-name="Active"
							checked="checked" validation="required"> <i></i> Active
						</label>
					</div>
					<div class="radio radio-inline">
					   <label class="i-checks"> <input type="radio"
							class="radiobox style-0" ng_model="territory.activeCust" 
							value="N" name="activeCust" friendly-name="Inactive"
							checked="checked" validation="required"> <i></i> Inactive
						</label>
					</div>
					
		        </div> -->
		        
	      </div>
	      
	      
        <div id="gfg1" style="font-size: 12px;">
           <div class="row book-widget-row">
		    <div class="col-sm-12 col-md-12 col-lg-12">		    	
		    	<div class="col-sm-12 col-md-12 col-lg-12">
		    		<div class ="padding-bottom-5">
		    		
		    		  
         			<br>
         			</div>
					<div  id="chartofaccounts-tree-left-bar">
						<input type="hidden" name="menuval" id="menuval">
						<div class="tree">
							
						</div>
						
					</div>
					<div>
						<table style="border:2px solid black;">
						<tbody>
						<tr>
						<th style="width: 39%; color: black;  " rowspan="2"> GRAND TOTAL</th>
						<th  style="    width: 5%;color: black;" ng-if="typeFlag=='Dry' || typeFlag=='All'">Dry 20 units</th>
						<th  style="    width: 5%;color: black;" ng-if="typeFlag=='Dry' || typeFlag=='All'">Dry 40 units</th>
						<th  style="    width: 5%;color: black;" ng-if="typeFlag=='Reefer' || typeFlag=='All'">RF 40 units</th>
						<th  style="    width: 5%;color: black;">TEU</th>
						<th ng-if="!flag" style="    width: 5%;color: black;">BL</th>
						<th ng-if="flag" style="    width: 5%;color: black;">D0</th>
						</tr>
						<tr>
 						 
						<td style="    width: 5%;color: black;" ng-if="typeFlag=='Dry' || typeFlag=='All'">{{d20grand}}</td>
						<td style="    width: 5%;color: black;" ng-if="typeFlag=='Dry' || typeFlag=='All'" >{{d40grand}}</td>
						<td style="    width: 5%;color: black;" ng-if="typeFlag=='Reefer' || typeFlag=='All'">{{feerergrand}}</td>
						<td style="    width: 5%;color: black;">{{tuesgrand}}</td>
						<td style="  width: 5%;color: black;">{{blcountgrand}}</td>
						</tr>
						</tbody>
						</table> 
						</div>
				</div>	
		    </div>
	    </div>
	    
        </div>
  
      <div id="gfg2" style="font-size: 12px;">
             <div class="row book-widget-row">
		    <div class="col-sm-12 col-md-12 col-lg-12">		    	
		    	<div class="col-sm-12 col-md-12 col-lg-12">
		    		<div class ="padding-bottom-5">
		    		
         			<br>
         			</div>
					<div  id="chartofaccounts-tree-left-bar">
						<input type="hidden" name="menuval" id="menuval">
						<div class="tree1" style="background-color:white;">
							
						</div>
						
					</div>
					<div>
						<table style="border:2px solid black;">
						<tbody>
						<tr>
						<th  style="width: 50%; color: black;  " rowspan="2"> GRAND TOTAL</th>
						<th  style="width: 3.5%;color: black;" ng-if="typeFlag=='Dry' || typeFlag=='All'">Actual D20</th>
						<th  style="width: 3.5%;color: black;" ng-if="typeFlag=='Dry' || typeFlag=='All'">Actual D40</th>
						<th  style="width: 3.5%;color: black;" ng-if="typeFlag=='Reefer' || typeFlag=='All'" >Actual R40</th>
						<th  style="width: 3.5%;color: black;">Actual Teus</th>
						<th  style="width: 3.5%;color: black;background-color:bisque;" ng-if="typeFlag=='Dry' || typeFlag=='All'">Outlook D20</th>
						<th  style="width: 3.5%;color: black;background-color:bisque;" ng-if="typeFlag=='Dry' || typeFlag=='All'" >Outlook D40</th>
						<th  style="width: 3.5%;color: black;background-color:bisque;" ng-if="typeFlag=='Reefer' || typeFlag=='All'">Outlook R40</th>
						<th  style="width: 3.5%;color: black;background-color:bisque;">Outlook Teus</th>
						<th  style="width: 3.5%;color: black;background-color:lavender;" ng-if="typeFlag=='Dry' || typeFlag=='All'">Variance D20</th>
						<th  style="width: 3.5%;color: black;background-color:lavender;" ng-if="typeFlag=='Dry' || typeFlag=='All'">Variance D40</th>
						<th  style="width: 3.5%;color: black;background-color:lavender;" ng-if="typeFlag=='Reefer' || typeFlag=='All'">Variance R40</th>
						<th  style="width: 3.5%;color: black;background-color:lavender;">Variance Teus</th>
						<!-- <th ng-if="!flag" style="    width: 5%;color: black;">BL</th>
						<th ng-if="flag" style="    width: 5%;color: black;">D0</th> -->
						</tr>
						<tr>
 						<td style="width: 3.5%;color: black;" ng-if="typeFlag=='Dry' || typeFlag=='All'">{{d20grand}}</td>
						<td style="width: 3.5%;color: black;" ng-if="typeFlag=='Dry' || typeFlag=='All'">{{d40grand}}</td>
						<td style="width: 3.5%;color: black;" ng-if="typeFlag=='Reefer' || typeFlag=='All'">{{feerergrand}}</td>
						<td style="width: 3.5%;color: black;">{{tuesgrand}}</td>
						<td style="width: 3.5%;color: black;background-color:bisque;" ng-if="typeFlag=='Dry' || typeFlag=='All'">{{d20grandout}}</td>
						<td style="width: 3.5%;color: black;background-color:bisque;" ng-if="typeFlag=='Dry' || typeFlag=='All'">{{d40grandout}}</td>
						<td style="width: 3.5%;color: black;background-color:bisque;" ng-if="typeFlag=='Reefer' || typeFlag=='All'">{{feerergrandout}}</td>
						<td style="width: 3.5%;color: black;background-color:bisque;">{{tuesgrandout}}</td>
						<td style="width: 3.5%;color: black;background-color:lavender;" ng-if="typeFlag=='Dry' || typeFlag=='All'">{{vard20grand}}</td>
						<td style="width: 3.5%;color: black;background-color:lavender;" ng-if="typeFlag=='Dry' || typeFlag=='All'">{{vard40grand}}</td>
						<td style="width: 3.5%;color: black;background-color:lavender;" ng-if="typeFlag=='Reefer' || typeFlag=='All'">{{varr40grand}}</td>
						<td style="width: 3.5%;color: black;background-color:lavender;">{{varteusgrand}}</td>
						
						<!-- <td style="  width: 5%;color: black;">{{blcountgrandout}}</td> -->
						</tr>
						</tbody>
						</table> 
						</div>
				</div>	
		    </div>
	    </div>
	    </div>
	    
	    
	    <div id="gfg3" style="font-size: 12px;">
           <div class="row book-widget-row">
		    <div class="col-sm-12 col-md-12 col-lg-12">		    	
		    	<div class="col-sm-12 col-md-12 col-lg-12">
		    		<div class ="padding-bottom-5">
		    		
		    		  
         			<br>
         			</div>
					<div  id="chartofaccounts-tree-left-bar">
						<input type="hidden" name="menuval" id="menuval">
						<div class="tree2" style="background-color:white;">
							
						</div>
						
					</div>
					<div>
						<table style="border:2px solid black;">
						<tbody>
						<tr>
						<th style="width: 39%; color: black;  " rowspan="2"> GRAND TOTAL</th>
						<th  style="    width: 5%;color: black;">Dry 20 units</th>
						<th  style="    width: 5%;color: black;">Dry 40 units</th>
						<th  style="    width: 5%;color: black;" >RF 40 units</th>
						<th  style="    width: 5%;color: black;">TEU</th>
						<th ng-if="!flag" style="    width: 5%;color: black;">BL</th>
						<th ng-if="flag" style="    width: 5%;color: black;">D0</th>
						</tr>
						<tr>
 						 
						<td style="    width: 5%;color: black;" >{{d20grandCust}}</td>
						<td style="    width: 5%;color: black;" >{{d40grandCust}}</td>
						<td style="    width: 5%;color: black;">{{reefergrandCust}}</td>
						<td style="    width: 5%;color: black;">{{tuesgrandCust}}</td>
						<td style="  width: 5%;color: black;">{{blcountgrandCust}}</td>
						</tr>
						</tbody>
						</table> 
						</div>
				</div>	
		    </div>
	    </div>
	    
        </div>
        
	    <div class="form-actions-tab" style="padding-top: 10% ;font-size: 12px;">
					<div class="row" align="center">
						<div class="col-md-12">
							<button class="btn btn-danger" type="button"
								data-ng-click="cancel();">
								<i class="fa fa-arrow-left"></i> BACK
							</button>
							<button class="btn btn-primary" data-ng-click="exportExcel()">
										<span class="fa fa-file-excel-o"></span>  Export to Excel
										<a id="terriEx" stype="display:none"
											href="filePath/Territory_Backsheet.xlsx"
											download="Territory_Backsheet.xlsx"></a>
									</button>	
						</div>
					</div>
				</div>
        
  
        
    </div>
	  
    </form>   
  </div>
 </div>
</div>
<script>
        $(function () {
            $("#gfg").tabs({
                active: 3
            });
        });
    </script>
